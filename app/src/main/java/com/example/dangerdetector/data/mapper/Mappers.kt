package com.example.dangerdetector.data.mapper

import com.example.dangerdetector.data.local.*
import com.example.dangerdetector.domain.model.*

fun ImageMetadata.toEntity() = ImageMetadataEntity(id, width, height, format, sourceType)
fun ImageMetadataEntity.toModel() = ImageMetadata(id, width, height, format, sourceType)
fun DetectionWithMetadata.toModel() = DetectionResult(result.id, result.imagePath, result.resultLabel, result.confidence, result.createdAt, result.processingTimeMs, metadata?.toModel())
fun AppSettingsEntity.toModel() = AppSettings(id, confidenceThreshold, isSoundEnabled, isFirstLaunch)
fun AppSettings.toEntity() = AppSettingsEntity(id, confidenceThreshold, isSoundEnabled, isFirstLaunch)
fun ModelInfoEntity.toModel() = ModelInfo(id, modelName, modelVersion, lastUpdated)
