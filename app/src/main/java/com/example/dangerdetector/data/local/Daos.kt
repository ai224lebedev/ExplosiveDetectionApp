package com.example.dangerdetector.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao interface DetectionResultDao {
    @Transaction @Query("SELECT * FROM detection_results ORDER BY createdAt DESC") fun getAll(): Flow<List<DetectionWithMetadata>>
    @Transaction @Query("SELECT * FROM detection_results WHERE id = :id") suspend fun getById(id: Int): DetectionWithMetadata?
    @Insert suspend fun insertMetadata(entity: ImageMetadataEntity): Long
    @Insert suspend fun insert(entity: DetectionResultEntity): Long
    @Query("DELETE FROM detection_results WHERE id = :id") suspend fun delete(id: Int)
}
@Dao interface AppSettingsDao {
    @Query("SELECT * FROM app_settings WHERE id = 1") fun observe(): Flow<AppSettingsEntity?>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsert(entity: AppSettingsEntity)
}
@Dao interface ModelInfoDao {
    @Query("SELECT * FROM model_info WHERE id = 1") suspend fun get(): ModelInfoEntity?
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsert(entity: ModelInfoEntity)
}
