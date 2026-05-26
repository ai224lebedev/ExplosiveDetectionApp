package com.example.dangerdetector.domain.usecase

import android.graphics.Bitmap
import com.example.dangerdetector.domain.model.*
import com.example.dangerdetector.domain.repository.*
import com.example.dangerdetector.ml.TFLiteClassifier
import kotlinx.coroutines.flow.Flow

class AnalyzeImageUseCase(private val classifier: TFLiteClassifier) {
    suspend operator fun invoke(bitmap: Bitmap, imagePath: String): DetectionResult {
        val started = System.currentTimeMillis()
        val prediction = classifier.classify(bitmap)
        return DetectionResult(
            imagePath = imagePath,
            resultLabel = prediction.label,
            confidence = prediction.confidence,
            processingTimeMs = System.currentTimeMillis() - started,
            metadata = ImageMetadata(width = bitmap.width, height = bitmap.height, format = "image/*", sourceType = "gallery/camera")
        )
    }
}
class SaveDetectionResultUseCase(private val repo: DetectionRepository) { suspend operator fun invoke(result: DetectionResult) = repo.saveResult(result) }
class GetDetectionHistoryUseCase(private val repo: DetectionRepository) { operator fun invoke(): Flow<List<DetectionResult>> = repo.getHistory() }
class GetDetectionDetailsUseCase(private val repo: DetectionRepository) { suspend operator fun invoke(id: Int): DetectionResult? = repo.getDetails(id) }
class DeleteDetectionUseCase(private val repo: DetectionRepository) { suspend operator fun invoke(id: Int) = repo.delete(id) }
class GenerateWarningUseCase { operator fun invoke(result: DetectionResult, threshold: Float): String? = if (result.confidence >= threshold && result.resultLabel == "Небезпечно") "Увага! Виявлено потенційно небезпечний об'єкт. Не торкайтеся предмета, відійдіть на безпечну відстань та повідомте фахівців." else null }
class GetSettingsUseCase(private val repo: SettingsRepository) { operator fun invoke(): Flow<AppSettings> = repo.getSettings() }
class UpdateSettingsUseCase(private val repo: SettingsRepository) { suspend operator fun invoke(settings: AppSettings) = repo.updateSettings(settings) }
