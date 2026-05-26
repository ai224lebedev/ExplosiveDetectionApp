package com.example.dangerdetector.domain.model

data class DetectionResult(
    val id: Int = 0,
    val imagePath: String,
    val resultLabel: String,
    val confidence: Float,
    val createdAt: Long = System.currentTimeMillis(),
    val processingTimeMs: Long = 0L,
    val metadata: ImageMetadata? = null
)

data class ImageMetadata(val id: Int = 0, val width: Int, val height: Int, val format: String, val sourceType: String)
data class AppSettings(val id: Int = 1, val confidenceThreshold: Float = 0.65f, val isSoundEnabled: Boolean = true, val isFirstLaunch: Boolean = false)
data class ModelInfo(val id: Int = 1, val modelName: String = "explosive_classifier.tflite", val modelVersion: String = "1.0", val lastUpdated: Long = System.currentTimeMillis())
