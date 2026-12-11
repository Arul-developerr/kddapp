package com.example.feature.ai

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.core.designsystem.CinematicScaffold
import com.example.core.designsystem.DockTab
import com.example.core.designsystem.EditorialHero
import com.example.core.designsystem.GlassFieldCard
import com.example.core.designsystem.LimeButton
import com.example.core.designsystem.SecondaryForestButton
import com.example.core.designsystem.SmartBanner
import com.example.core.designsystem.StatusPill
import com.example.core.designsystem.ThulirChoiceChip
import com.example.core.designsystem.ThulirColors
import com.example.core.designsystem.ThulirField
import com.example.core.designsystem.VignetteCardRow
import com.example.core.i18n.AppLocale
import com.example.core.i18n.ThulirText
import com.example.navigation.ScreenIds
import com.example.presentation.AiUiState
import com.example.presentation.ThulirAppState
import com.example.presentation.ThulirViewModel

@Composable
fun ThulirAiScreenHost(
    screenId: Int,
    argId: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    when (screenId) {
        ScreenIds.AI_ASSISTANT -> AiAssistant081(state, viewModel, onNavigate, onSelectTab, onBack)
        ScreenIds.VOICE_INTERACTION -> VoiceInteraction082(state, viewModel, onNavigate, onBack)
        ScreenIds.CONVERSATION_HISTORY -> ConversationHistory083(state, viewModel, onNavigate, onBack)
        ScreenIds.SAVED_ANSWERS -> SavedAnswers084(state, viewModel, onNavigate, onBack)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AiAssistant081(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    var prompt by remember { mutableStateOf("") }
    var lastAsked by remember { mutableStateOf("") }

    val quickPrompts = listOf(
        ThulirText.pick(locale, "How to check drip subsidy documents?", "சொட்டு நீர் மானிய ஆவணங்கள் என்ன?"),
        ThulirText.pick(locale, "Paddy moisture check before harvest", "நெல் அறுவடைக்கு முன் ஈரப்பதம் சரிபார்ப்பு"),
        ThulirText.pick(locale, "Safe organic soil carbon steps", "மண் கரிம சத்து அதிகரிக்கும் பாதுகாப்பான வழிகள்")
    )

    CinematicScaffold(
        screenTag = "screen_081",
        showBack = true,
        activeTab = DockTab.HOME,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        onSelectTab = onSelectTab,
        bottomCta = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    ThulirField(
                        label = ThulirText.pick(locale, "Ask Thulir AI", "துளிர் AI-இடம் கேளுங்கள்"),
                        value = prompt,
                        onValueChange = { prompt = it },
                        placeholder = ThulirText.pick(locale, "Ask in Tamil or English...", "தமிழ் அல்லது ஆங்கிலத்தில் கேளுங்கள்..."),
                        tag = "ai_prompt_input",
                        onDone = {
                            if (prompt.isNotBlank()) {
                                lastAsked = prompt
                                viewModel.askThulirAi(prompt)
                                prompt = ""
                            }
                        }
                    )
                }
                LimeButton(
                    text = ThulirText.pick(locale, "Ask", "கேள்"),
                    enabled = prompt.isNotBlank() && state.aiUiState !is AiUiState.Loading && state.aiUiState !is AiUiState.Streaming,
                    loading = state.aiUiState is AiUiState.Loading,
                    onClick = {
                        lastAsked = prompt
                        viewModel.askThulirAi(prompt)
                        prompt = ""
                    },
                    modifier = Modifier.padding(top = 18.dp).fillMaxWidth(0.26f),
                    tag = "ai_send_btn"
                )
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "THULIR AI · LIVE ASSISTANT",
                title = ThulirText.pick(locale, "Bilingual Farm Assistant", "இருமொழி விவசாய உதவியாளர்"),
                subtitle = ThulirText.pick(
                    locale,
                    "AI-assisted guidance for schemes, crops, and planning. Always verify official rules & chemical treatments locally.",
                    "திட்டங்கள் மற்றும் பயிர் ஆலோசனைக்கு AI உதவி. அதிகாரப்பூர்வ விதிகளை உள்ளூரில் உறுதிசெய்க."
                )
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ThulirChoiceChip("Voice Ask", false, { onNavigate(ScreenIds.VOICE_INTERACTION, "") })
                ThulirChoiceChip("History", false, { onNavigate(ScreenIds.CONVERSATION_HISTORY, "") })
                ThulirChoiceChip("Saved (${state.savedAiAnswers.size})", false, { onNavigate(ScreenIds.SAVED_ANSWERS, "") })
                ThulirChoiceChip("New Chat", false, { viewModel.startNewAiConversation() })
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                quickPrompts.forEach { qp ->
                    ThulirChoiceChip(
                        label = qp,
                        selected = false,
                        onClick = {
                            lastAsked = qp
                            viewModel.askThulirAi(qp)
                        }
                    )
                }
            }

            state.aiMessages.forEach { msg ->
                GlassFieldCard(selected = msg.isUser) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (msg.isUser) "You · ${msg.timestamp}" else "Thulir AI · ${msg.timestamp}",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = ThulirColors.InkMuted
                        )
                        if (!msg.isUser) {
                            IconButton(
                                onClick = {
                                    viewModel.saveAiAnswer(
                                        question = lastAsked.ifBlank { "Saved Thulir AI guidance" },
                                        answer = msg.text,
                                        sources = msg.sources
                                    )
                                }
                            ) {
                                Icon(Icons.Filled.Bookmark, contentDescription = "Save AI answer", tint = ThulirColors.InkPrimary)
                            }
                        }
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(msg.text, style = MaterialTheme.typography.bodyLarge, color = ThulirColors.InkPrimary)
                    if (msg.sources.isNotEmpty()) {
                        Spacer(Modifier.height(8.dp))
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            msg.sources.forEach { src -> StatusPill(text = src) }
                        }
                    }
                    if (!msg.safetyNote.isNullOrBlank()) {
                        Spacer(Modifier.height(6.dp))
                        Text(msg.safetyNote, style = MaterialTheme.typography.labelMedium, color = ThulirColors.WarningOnIvory)
                    }
                }
            }

            when (val ui = state.aiUiState) {
                AiUiState.Loading -> {
                    SmartBanner {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            CircularProgressIndicator(color = ThulirColors.LimeEnd)
                            Text("Thinking with Thulir AI...", color = ThulirColors.IvoryText)
                        }
                    }
                }
                is AiUiState.Streaming -> {
                    GlassFieldCard {
                        StatusPill(text = "Streaming live answer...", isGold = true)
                        Spacer(Modifier.height(6.dp))
                        Text(ui.partial, style = MaterialTheme.typography.bodyLarge, color = ThulirColors.InkPrimary)
                    }
                }
                is AiUiState.Error -> {
                    GlassFieldCard {
                        StatusPill(text = "AI Request Issue", isError = true)
                        Spacer(Modifier.height(6.dp))
                        Text(ui.message, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.ErrorOnIvory)
                        if (lastAsked.isNotBlank()) {
                            Spacer(Modifier.height(8.dp))
                            SecondaryForestButton(
                                text = "Retry Last Question",
                                onClick = { viewModel.askThulirAi(lastAsked) },
                                tag = "ai_retry_btn"
                            )
                        }
                    }
                }
                AiUiState.Idle -> Unit
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun VoiceInteraction082(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val locale = state.profile.locale
    var transcript by remember { mutableStateOf(state.voiceTranscript) }
    var listening by remember { mutableStateOf(false) }
    var voiceStatus by remember { mutableStateOf("Tap the microphone to speak in Tamil or English, or type below.") }

    val speechRecognizer = remember {
        if (SpeechRecognizer.isRecognitionAvailable(context)) {
            SpeechRecognizer.createSpeechRecognizer(context)
        } else null
    }

    DisposableEffect(speechRecognizer) {
        speechRecognizer?.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {
                listening = true
                voiceStatus = "Listening..."
            }
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {
                listening = false
                voiceStatus = "Processing speech..."
            }
            override fun onError(error: Int) {
                listening = false
                voiceStatus = "Voice capture unavailable on this device ($error). You can type or edit your question below."
            }
            override fun onResults(results: Bundle?) {
                listening = false
                val heard = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull().orEmpty()
                if (heard.isNotBlank()) {
                    transcript = heard
                    viewModel.setVoiceTranscript(heard)
                    voiceStatus = "Captured transcript — review and send to Thulir AI."
                }
            }
            override fun onPartialResults(partialResults: Bundle?) {
                val partial = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull().orEmpty()
                if (partial.isNotBlank()) transcript = partial
            }
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
        onDispose {
            speechRecognizer?.destroy()
        }
    }

    fun startSpeechCapture() {
        if (speechRecognizer == null) {
            voiceStatus = "On-device speech recognizer is not installed. Type your question below."
            return
        }
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, if (locale == AppLocale.TAMIL) "ta-IN" else "en-IN")
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
        }
        speechRecognizer.startListening(intent)
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            startSpeechCapture()
        } else {
            voiceStatus = "Microphone permission denied. Type your question directly below."
        }
    }

    CinematicScaffold(
        screenTag = "screen_082",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = "Send to Thulir AI",
                enabled = transcript.isNotBlank(),
                onClick = {
                    viewModel.setVoiceTranscript(transcript)
                    viewModel.askThulirAi(transcript)
                    onNavigate(ScreenIds.AI_ASSISTANT, "")
                },
                tag = "voice_send_ai_btn"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "VOICE ASSISTANT",
                title = ThulirText.pick(locale, "Speak in Tamil or English", "தமிழ் அல்லது ஆங்கிலத்தில் பேசுங்கள்"),
                subtitle = "Optional microphone permission with full editable text fallback."
            )

            SmartBanner {
                Text(voiceStatus, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.IvoryText)
                Spacer(Modifier.height(12.dp))
                LimeButton(
                    text = if (listening) "Stop Listening" else "Tap to Speak (${if (locale == AppLocale.TAMIL) "ta-IN" else "en-IN"})",
                    onClick = {
                        if (listening) {
                            speechRecognizer?.stopListening()
                            listening = false
                        } else {
                            val granted = ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
                            if (granted) startSpeechCapture() else micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        }
                    },
                    tag = "voice_mic_btn"
                )
            }

            ThulirField(
                label = "Editable transcript / fallback text",
                value = transcript,
                onValueChange = {
                    transcript = it
                    viewModel.setVoiceTranscript(it)
                },
                placeholder = "Review heard words or type your farming question...",
                singleLine = false,
                tag = "voice_transcript_input"
            )
        }
    }
}

@Composable
private fun ConversationHistory083(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    CinematicScaffold(
        screenTag = "screen_083",
        showBack = true,
        showActions = false,
        onBack = onBack
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "AI SESSIONS",
                title = "Conversation History",
                subtitle = "Resume your active thread or start a fresh consultation."
            )

            VignetteCardRow(
                title = "Active Session (${state.aiMessages.size} messages)",
                subtitle = state.aiMessages.lastOrNull()?.text?.take(90) ?: "Start chatting with Thulir AI",
                badge = "Current",
                icon = Icons.Filled.History,
                onClick = { onNavigate(ScreenIds.AI_ASSISTANT, "") }
            )

            SecondaryForestButton(
                text = "Start Fresh Conversation",
                onClick = {
                    viewModel.startNewAiConversation()
                    onNavigate(ScreenIds.AI_ASSISTANT, "")
                },
                tag = "history_new_chat_btn"
            )
        }
    }
}

@Composable
private fun SavedAnswers084(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    CinematicScaffold(
        screenTag = "screen_084",
        showBack = true,
        showActions = false,
        onBack = onBack
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "BOOKMARKED GUIDANCE",
                title = "Saved AI Answers",
                subtitle = "Keep key scheme steps and seasonal guidance handy offline."
            )

            if (state.savedAiAnswers.isEmpty()) {
                GlassFieldCard {
                    Text("No saved answers yet.", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Text("Tap the bookmark icon on any Thulir AI response to save it here.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                }
            } else {
                state.savedAiAnswers.forEach { item ->
                    GlassFieldCard {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text(item.question, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary, modifier = Modifier.weight(1f))
                            IconButton(onClick = { viewModel.removeSavedAiAnswer(item.id) }) {
                                Icon(Icons.Filled.Delete, contentDescription = "Delete saved answer", tint = ThulirColors.InkMuted)
                            }
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(item.answer, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                        Spacer(Modifier.height(6.dp))
                        StatusPill(text = "${item.savedAt} · ${item.sources.joinToString(", ")}")
                    }
                }
            }
        }
    }
}
