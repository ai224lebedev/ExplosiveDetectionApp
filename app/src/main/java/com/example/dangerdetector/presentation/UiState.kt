package com.example.dangerdetector.presentation

import android.graphics.Bitmap
import android.net.Uri
import com.example.dangerdetector.domain.model.DetectionResult

data class AnalysisUiState(val selectedImage: Uri? = null, val bitmap: Bitmap? = null, val isLoading: Boolean = false, val result: DetectionResult? = null, val warningMessage: String? = null, val error: String? = null)
data class HistoryUiState(val items: List<DetectionResult> = emptyList(), val isEmpty: Boolean = true, val selectedItemId: Int? = null)
