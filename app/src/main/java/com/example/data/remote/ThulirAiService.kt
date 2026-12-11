package com.example.data.remote

import android.util.Log
import com.example.core.i18n.AppLocale
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout

private const val AI_TAG = "ThulirAiService"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

class ThulirAiService {

    private fun buildSystemPrompt(locale: AppLocale, district: String, crops: List<String>): String {
        val langRule = if (locale == AppLocale.TAMIL) {
            "Respond primarily in clear, respectful Tamil (தமிழ்) suitable for rural Tamil Nadu farmers, with brief English terms for official scheme acronyms like PM-KISAN or PMFBY."
        } else {
            "Respond in clear, simple English suited for Tamil Nadu farmers, keeping sentences short and practical."
        }
        return """
            You are Thulir AI (துளிர் AI), an agricultural information helper for farmers in Tamil Nadu, India.
            Farmer context: District=$district, Crops=${crops.joinToString(", ")}.
            $langRule
            Strict safety & honesty rules:
            1. Never invent government scheme benefit amounts, application deadlines, or guarantee scheme approval. Direct the farmer to verify on official TN Agri (tnagrisnet.tn.gov.in) or PM-KISAN / PMFBY portals.
            2. Never prescribe chemical pesticide or fertilizer dosages or provide authoritative plant disease or veterinary medical diagnoses. For pests, disease, or cattle health, advise consulting the local Agricultural Extension Officer or veterinarian.
            3. Do not claim to process payments, loans, or official scheme submissions.
            4. Keep responses concise (4-6 bullet points max) and include a short "Sources to verify" line at the end.
        """.trimIndent()
    }

    private fun createModel(
        modelName: String,
        level: ThinkingLevel,
        systemPrompt: String
    ): GenerativeModel = Firebase.ai.generativeModel(
        modelName = modelName,
        systemInstruction = content { text(systemPrompt) },
        generationConfig = generationConfig {
            thinkingConfig = thinkingConfig {
                thinkingLevel = level
            }
        }
    )

    private fun isTransientFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val msg = e.message.orEmpty().lowercase()
            if ("app check" in msg || NON_TRANSIENT_HTTP_REGEX.containsMatchIn(msg)) return false
            return TRANSIENT_HTTP_REGEX.containsMatchIn(msg) || TRANSIENT_PHRASES.any { it in msg }
        }
        return false
    }

    suspend fun askStream(
        question: String,
        locale: AppLocale,
        district: String,
        crops: List<String>,
        onChunk: (String) -> Unit
    ): String {
        val systemPrompt = buildSystemPrompt(locale, district, crops)
        val primary by lazy { createModel("gemini-4-hydrogen", ThinkingLevel.LOW, systemPrompt) }
        val fallback by lazy { createModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL, systemPrompt) }

        suspend fun streamFrom(model: GenerativeModel): String {
            val acc = StringBuilder()
            model.generateContentStream(question).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    acc.append(delta)
                    onChunk(acc.toString())
                }
            }
            return acc.toString()
        }

        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { streamFrom(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(AI_TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; failing over to flash-lite", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientFailure(e)) {
                Log.e(AI_TAG, "Non-transient Firebase AI failure", e)
                throw e
            }
            Log.w(AI_TAG, "Transient Firebase AI error; failing over to flash-lite", e)
        }

        return withTimeout(FALLBACK_TIMEOUT_MS) { streamFrom(fallback) }
    }
}
