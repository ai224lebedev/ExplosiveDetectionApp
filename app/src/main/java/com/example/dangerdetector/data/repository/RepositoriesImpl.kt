package com.example.dangerdetector.data.repository

import com.example.dangerdetector.data.local.*
import com.example.dangerdetector.data.mapper.*
import com.example.dangerdetector.domain.model.*
import com.example.dangerdetector.domain.repository.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DetectionRepositoryImpl(private val dao: DetectionResultDao) : DetectionRepository {
    override suspend fun saveResult(result: DetectionResult) {
        val metadataId = result.metadata?.let { dao.insertMetadata(it.toEntity()).toInt() }
        dao.insert(DetectionResultEntity(imagePath = result.imagePath, resultLabel = result.resultLabel, confidence = result.confidence, createdAt = result.createdAt, processingTimeMs = result.processingTimeMs, metadataId = metadataId))
    }
    override fun getHistory(): Flow<List<DetectionResult>> = dao.getAll().map { list -> list.map { it.toModel() } }
    override suspend fun getDetails(id: Int): DetectionResult? = dao.getById(id)?.toModel()
    override suspend fun delete(id: Int) = dao.delete(id)
}

class SettingsRepositoryImpl(private val dao: AppSettingsDao) : SettingsRepository {
    override fun getSettings(): Flow<AppSettings> = dao.observe().map { it?.toModel() ?: AppSettings() }
    override suspend fun updateSettings(settings: AppSettings) = dao.upsert(settings.toEntity())
}

class ModelRepositoryImpl(private val dao: ModelInfoDao) : ModelRepository {
    override suspend fun getModelInfo(): ModelInfo = dao.get()?.toModel() ?: ModelInfo()
}
