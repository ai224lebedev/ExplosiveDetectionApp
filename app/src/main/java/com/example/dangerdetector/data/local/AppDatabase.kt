package com.example.dangerdetector.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [DetectionResultEntity::class, ImageMetadataEntity::class, AppSettingsEntity::class, ModelInfoEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun detectionResultDao(): DetectionResultDao
    abstract fun appSettingsDao(): AppSettingsDao
    abstract fun modelInfoDao(): ModelInfoDao
}
