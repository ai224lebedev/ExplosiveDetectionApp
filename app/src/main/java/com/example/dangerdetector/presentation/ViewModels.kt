package com.example.dangerdetector.presentation

import android.app.Application
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.lifecycle.*
import com.example.dangerdetector.DangerDetectorApp
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ImageAnalysisViewModel(application: Application) : AndroidViewModel(application) {
    private val c = (application as DangerDetectorApp).appContainer

    private val _state = MutableStateFlow(AnalysisUiState())
    val state: StateFlow<AnalysisUiState> = _state.asStateFlow()

    fun updateSelectedImage(uri: Uri) = viewModelScope.launch {
        val bitmap = getApplication<Application>()
            .contentResolver
            .openInputStream(uri)
            ?.use { BitmapFactory.decodeStream(it) }

        _state.update {
            it.copy(
                selectedImage = uri,
                bitmap = bitmap,
                result = null,
                warningMessage = null,
                error = null
            )
        }
    }

    fun analyzeImage() = viewModelScope.launch {
        val bitmap = _state.value.bitmap
            ?: return@launch _state.update { it.copy(error = "Спочатку оберіть зображення") }

        _state.update { it.copy(isLoading = true, error = null) }

        runCatching {
            val result = c.analyzeImage(bitmap, _state.value.selectedImage.toString())
            val threshold = c.getSettings().first().confidenceThreshold

            _state.update {
                it.copy(
                    isLoading = false,
                    result = result,
                    warningMessage = c.warning(result, threshold)
                )
            }
        }.onFailure { e ->
            _state.update {
                it.copy(
                    isLoading = false,
                    error = e.message ?: "Помилка аналізу"
                )
            }
        }
    }

    fun saveResult() = viewModelScope.launch {
        _state.value.result?.let { c.saveResult(it) }
    }

    fun clearResult() = _state.update { AnalysisUiState() }
}

class HistoryViewModel(application: Application) : AndroidViewModel(application) {
    private val c = (application as DangerDetectorApp).appContainer

    val state: StateFlow<HistoryUiState> =
        c.getHistory()
            .map { HistoryUiState(items = it, isEmpty = it.isEmpty()) }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                HistoryUiState()
            )

    fun deleteItem(id: Int) = viewModelScope.launch {
        c.deleteDetection(id)
    }
}