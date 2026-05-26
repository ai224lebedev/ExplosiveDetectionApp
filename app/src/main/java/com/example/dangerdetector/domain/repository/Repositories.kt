package com.example.dangerdetector.domain.repository

import com.example.dangerdetector.domain.model.*
import kotlinx.coroutines.flow.Flow

interface DetectionRepository {
    suspend fun saveResult(result: DetectionResult)
    fun getHistory(): Flow<List<DetectionResult>>
    suspend fun getDetails(id: Int): DetectionResult?
    suspend fun delete(id: Int)
}

interface SettingsRepository {
    fun getSettings(): Flow<AppSettings>
    suspend fun updateSettings(settings: AppSettings)
}

interface ModelRepository { suspend fun getModelInfo(): ModelInfo }
