package com.example.data.remote

import android.content.Context
import android.util.Log
import androidx.annotation.Keep
import com.example.R
import com.example.domain.model.FarmActivityItem
import com.example.domain.model.FarmWorkspace
import com.example.domain.model.FinanceTransactionItem
import com.example.domain.model.MarketplaceListing
import com.example.domain.model.UserProfile
import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import org.json.JSONArray
import org.json.JSONObject

enum class OperationType(val value: String) {
    CREATE("create"),
    UPDATE("update"),
    DELETE("delete"),
    LIST("list"),
    GET("get"),
    WRITE("write"),
}

fun handleFirestoreError(exception: Throwable, operationType: OperationType, path: String?): String {
    val causes = generateSequence(exception) { it.cause }
    val rootError = causes.firstOrNull { it is FirebaseFirestoreException }
        ?: causes.firstOrNull { it !is CancellationException }
        ?: exception

    val auth = FirebaseAuth.getInstance()
    val currentUser = auth.currentUser

    val providerInfoList = currentUser?.providerData?.map { provider ->
        JSONObject().apply {
            put("providerId", provider.providerId)
            put("email", provider.email)
        }
    } ?: emptyList()

    val authInfoJson = JSONObject().apply {
        put("userId", currentUser?.uid)
        put("email", currentUser?.email)
        put("emailVerified", currentUser?.isEmailVerified)
        put("tenantId", currentUser?.tenantId)
        put("providerInfo", JSONArray(providerInfoList))
    }

    val errorInfoJson = JSONObject().apply {
        put("error", rootError.message ?: rootError.toString())
        put("operationType", operationType.value)
        put("path", path)
        put("authInfo", authInfoJson)
    }

    val jsonString = errorInfoJson.toString()
    Log.e("FirestoreError", "Firestore Error: $jsonString")
    return jsonString
}

@Keep
@IgnoreExtraProperties
data class CloudTransactionDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val kind: String = "EXPENSE",
    val category: String = "",
    val crop: String = "",
    val amountPaise: Long = 0L,
    val dateLocal: String = "",
    val note: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudListingDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val sellerName: String = "",
    val type: String = "PRODUCE",
    val title: String = "",
    val quantity: Double = 0.0,
    val unit: String = "kg",
    val pricePaise: Long = 0L,
    val district: String = "",
    val status: String = "ACTIVE",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

class FirestoreCloudSync(private val db: FirebaseFirestore) {

    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private val auth = Firebase.auth

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
    }

    fun isSignedIn(): Boolean = !auth.currentUser?.uid.isNullOrBlank()

    suspend fun syncUserProfile(profile: UserProfile): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val path = "users/$uid"
        return try {
            val docRef = db.collection("users").document(uid)
            val existing = docRef.get().await()
            if (existing.exists()) {
                val patch = mapOf<String, Any?>(
                    "displayName" to profile.displayName.take(80).ifBlank { "Farmer" },
                    "locale" to profile.locale.code,
                    "district" to profile.district.take(60).ifBlank { "Krishnagiri" },
                    "village" to profile.village.take(60),
                    "contactConsent" to profile.contactConsent,
                    "onboardingComplete" to profile.onboardingComplete,
                    "updatedAt" to FieldValue.serverTimestamp()
                ).filterValues { it != null }
                docRef.update(patch).await()
            } else {
                val payload = mapOf<String, Any?>(
                    "userId" to uid,
                    "displayName" to profile.displayName.take(80).ifBlank { "Farmer" },
                    "role" to profile.role.name,
                    "locale" to profile.locale.code,
                    "district" to profile.district.take(60).ifBlank { "Krishnagiri" },
                    "village" to profile.village.take(60),
                    "contactConsent" to profile.contactConsent,
                    "onboardingComplete" to profile.onboardingComplete,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                ).filterValues { it != null }
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun syncFarm(farm: FarmWorkspace): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val safeId = farm.id.replace(Regex("[^a-zA-Z0-9_\\-]"), "_")
        val path = "users/$uid/farms/$safeId"
        return try {
            val payload = mapOf(
                "userId" to uid,
                "name" to farm.name.take(80),
                "acres" to farm.acres.coerceAtLeast(0.1),
                "tenure" to farm.tenure.take(40),
                "irrigation" to farm.irrigation.take(60),
                "district" to farm.district.take(60),
                "primaryCrop" to farm.primaryCrop.take(60),
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            db.collection("users").document(uid).collection("farms").document(safeId).set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun syncTransaction(tx: FinanceTransactionItem): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val safeId = tx.id.replace(Regex("[^a-zA-Z0-9_\\-]"), "_")
        val path = "users/$uid/transactions/$safeId"
        return try {
            require(tx.amountPaise > 0L) { "Transaction amount must be positive" }
            val payload = mapOf<String, Any?>(
                "userId" to uid,
                "kind" to tx.kind.name,
                "category" to tx.category.take(60),
                "crop" to tx.crop.take(60),
                "amountPaise" to tx.amountPaise,
                "dateLocal" to tx.dateLocal.take(20),
                "note" to tx.note.take(240).ifBlank { null },
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null }
            db.collection("users").document(uid).collection("transactions").document(safeId).set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun syncActivity(activity: FarmActivityItem): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val safeId = activity.id.replace(Regex("[^a-zA-Z0-9_\\-]"), "_")
        val path = "users/$uid/activities/$safeId"
        return try {
            val payload = mapOf<String, Any?>(
                "userId" to uid,
                "farmName" to activity.farmName.take(80),
                "title" to activity.title.take(120),
                "dateLocal" to activity.dateLocal.take(20),
                "done" to activity.done,
                "notes" to activity.notes.take(300).ifBlank { null },
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null }
            db.collection("users").document(uid).collection("activities").document(safeId).set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun syncChecklist(schemeId: String, readyKeys: List<String>, totalCount: Int): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val safeId = schemeId.replace(Regex("[^a-zA-Z0-9_\\-]"), "_")
        val path = "users/$uid/checklists/$safeId"
        return try {
            val payload = mapOf(
                "userId" to uid,
                "schemeId" to safeId,
                "readyCount" to readyKeys.size,
                "totalCount" to totalCount.coerceAtLeast(1),
                "readyKeys" to readyKeys.take(20),
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            db.collection("users").document(uid).collection("checklists").document(safeId).set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun publishListing(listing: MarketplaceListing): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val safeId = listing.id.replace(Regex("[^a-zA-Z0-9_\\-]"), "_")
        val path = "listings/$safeId"
        return try {
            val payload = mapOf(
                "userId" to uid,
                "sellerName" to listing.sellerName.take(80),
                "type" to listing.type.name,
                "title" to listing.title.take(120),
                "quantity" to listing.quantity.coerceAtLeast(0.1),
                "unit" to listing.unit.take(32),
                "pricePaise" to listing.pricePaise.coerceAtLeast(1L),
                "district" to listing.district.take(60),
                "status" to "ACTIVE",
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            db.collection("listings").document(safeId).set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun submitReport(reportId: String, targetType: String, targetId: String, reason: String): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val safeId = reportId.replace(Regex("[^a-zA-Z0-9_\\-]"), "_")
        val path = "reports/$safeId"
        return try {
            val payload = mapOf(
                "reporterUid" to uid,
                "targetType" to targetType.take(40),
                "targetId" to targetId.take(128),
                "reason" to reason.take(240),
                "status" to "OPEN",
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            db.collection("reports").document(safeId).set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    fun observeCloudTransactions(): Flow<List<CloudTransactionDoc>> = flow {
        val uid = requireUserId()
        val path = "users/$uid/transactions"
        emitAll(
            db.collection("users").document(uid).collection("transactions")
                .snapshots()
                .map { snap -> snap.toObjects(CloudTransactionDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .catch { error ->
                    val fsError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (fsError == null && error is CancellationException) throw error
                    val toLog = fsError ?: (error as? Exception)
                    if (toLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(toLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeActiveListings(): Flow<List<CloudListingDoc>> = flow {
        val uid = requireUserId()
        val path = "listings"
        emitAll(
            db.collection("listings")
                .whereEqualTo("status", "ACTIVE")
                .snapshots()
                .map { snap -> snap.toObjects(CloudListingDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .catch { error ->
                    val fsError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (fsError == null && error is CancellationException) throw error
                    val toLog = fsError ?: (error as? Exception)
                    if (toLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(toLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }
}
