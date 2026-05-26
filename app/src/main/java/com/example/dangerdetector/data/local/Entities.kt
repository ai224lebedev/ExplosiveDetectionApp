package com.example.dangerdetector.data.local

import androidx.room.*

@Entity(tableName = "image_metadata")
data class ImageMetadataEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val width: Int,
    val height: Int,
    val format: String,
    val sourceType: String
)

@Entity(
    tableName = "detection_results",
    foreignKeys = [ForeignKey(entity = ImageMetadataEntity::class, parentColumns = ["id"], childColumns = ["metadataId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index("metadataId")]
)
data class DetectionResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val imagePath: String,
    val resultLabel: String,
    val confidence: Float,
    val createdAt: Long,
    val processingTimeMs: Long,
    val metadataId: Int?
)

@Entity(tableName = "app_settings")
data class AppSettingsEntity(@PrimaryKey val id: Int = 1, val confidenceThreshold: Float = 0.65f, val isSoundEnabled: Boolean = true, val isFirstLaunch: Boolean = false)

@Entity(tableName = "model_info")
data class ModelInfoEntity(@PrimaryKey val id: Int = 1, val modelName: String, val modelVersion: String, val lastUpdated: Long)

data class DetectionWithMetadata(
    @Embedded val result: DetectionResultEntity,
    @Relation(parentColumn = "metadataId", entityColumn = "id") val metadata: ImageMetadataEntity?
)
