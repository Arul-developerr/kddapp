package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "local_profile")
data class LocalProfileEntity(
    @PrimaryKey val id: Int = 1,
    val uid: String = "demo_farmer_1",
    val displayName: String = "Arulselvan",
    val roleName: String = "FARMER",
    val localeCode: String = "en",
    val district: String = "Krishnagiri",
    val village: String = "Bargur",
    val cropsCsv: String = "Paddy,Tomato",
    val contactConsent: Boolean = false,
    val sharePreciseLocation: Boolean = false,
    val allowVoiceInput: Boolean = false,
    val readAloudEnabled: Boolean = false,
    val lowDataMode: Boolean = false,
    val onboardingComplete: Boolean = false,
    val updatedAtMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "listing_drafts")
data class ListingDraftEntity(
    @PrimaryKey val draftId: String,
    val ownerUid: String,
    val typeName: String,
    val title: String,
    val cropOrBreed: String,
    val quantityText: String,
    val unit: String,
    val priceRupeesText: String,
    val district: String,
    val village: String,
    val photoUri: String?,
    val updatedAtMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "scheme_checklists")
data class SchemeChecklistEntity(
    @PrimaryKey val schemeId: String,
    val readyKeysCsv: String,
    val totalCount: Int,
    val updatedAtMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "offline_downloads")
data class OfflineDownloadEntity(
    @PrimaryKey val itemId: String,
    val kind: String, // SCHEME or GUIDE
    val title: String,
    val summary: String,
    val sourceCheckedAt: String,
    val savedAtMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "local_transactions")
data class LocalTransactionEntity(
    @PrimaryKey val id: String,
    val ownerUid: String,
    val kindName: String,
    val category: String,
    val crop: String,
    val amountPaise: Long,
    val dateLocal: String,
    val note: String
)

@Dao
interface ThulirDao {
    @Query("SELECT * FROM local_profile WHERE id = 1")
    fun observeProfile(): Flow<LocalProfileEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveProfile(profile: LocalProfileEntity)

    @Query("DELETE FROM local_profile")
    suspend fun clearProfile()

    @Query("SELECT * FROM listing_drafts ORDER BY updatedAtMs DESC")
    fun observeDrafts(): Flow<List<ListingDraftEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveDraft(draft: ListingDraftEntity)

    @Query("DELETE FROM listing_drafts WHERE draftId = :draftId")
    suspend fun deleteDraft(draftId: String)

    @Query("SELECT * FROM scheme_checklists")
    fun observeChecklists(): Flow<List<SchemeChecklistEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveChecklist(entity: SchemeChecklistEntity)

    @Query("SELECT * FROM offline_downloads ORDER BY savedAtMs DESC")
    fun observeOfflineDownloads(): Flow<List<OfflineDownloadEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveOfflineDownload(entity: OfflineDownloadEntity)

    @Query("DELETE FROM offline_downloads WHERE itemId = :itemId")
    suspend fun deleteOfflineDownload(itemId: String)

    @Query("SELECT * FROM local_transactions ORDER BY dateLocal DESC")
    fun observeTransactions(): Flow<List<LocalTransactionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveTransaction(entity: LocalTransactionEntity)

    @Query("DELETE FROM local_transactions WHERE id = :id")
    suspend fun deleteTransaction(id: String)

    @Query("DELETE FROM local_transactions")
    suspend fun clearTransactions()
}

@Database(
    entities = [
        LocalProfileEntity::class,
        ListingDraftEntity::class,
        SchemeChecklistEntity::class,
        OfflineDownloadEntity::class,
        LocalTransactionEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class ThulirRoomDatabase : RoomDatabase() {
    abstract fun thulirDao(): ThulirDao

    companion object {
        @Volatile
        private var INSTANCE: ThulirRoomDatabase? = null

        fun getInstance(context: Context): ThulirRoomDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    ThulirRoomDatabase::class.java,
                    "thulir_offline_db"
                ).fallbackToDestructiveMigration().build().also { INSTANCE = it }
            }
        }
    }
}
