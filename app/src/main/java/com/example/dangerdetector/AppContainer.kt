package com.example.dangerdetector

import android.content.Context
import androidx.room.Room
import com.example.dangerdetector.data.local.AppDatabase
import com.example.dangerdetector.data.repository.*
import com.example.dangerdetector.domain.usecase.*
import com.example.dangerdetector.ml.TFLiteClassifier

class AppContainer(context: Context) {
    val db: AppDatabase = Room.databaseBuilder(context, AppDatabase::class.java, "danger_detector.db").build()
    val detectionRepo = DetectionRepositoryImpl(db.detectionResultDao())
    val settingsRepo = SettingsRepositoryImpl(db.appSettingsDao())
    val classifier = TFLiteClassifier(context)
    val analyzeImage = AnalyzeImageUseCase(classifier)
    val saveResult = SaveDetectionResultUseCase(detectionRepo)
    val getHistory = GetDetectionHistoryUseCase(detectionRepo)
    val getDetails = GetDetectionDetailsUseCase(detectionRepo)
    val deleteDetection = DeleteDetectionUseCase(detectionRepo)
    val warning = GenerateWarningUseCase()
    val getSettings = GetSettingsUseCase(settingsRepo)
}
