package com.example.dangerdetector.ml

import android.content.Context
import android.graphics.Bitmap
import org.tensorflow.lite.Interpreter
import java.nio.ByteBuffer
import java.nio.ByteOrder

class TFLiteClassifier(private val context: Context) {

    data class Prediction(
        val label: String,
        val confidence: Float
    )

    private val inputSize = 224
    private var interpreter: Interpreter? = null
    private var initError: String? = null

    init {
        try {
            val modelBuffer = loadModelFile("explosive_classifier.tflite")
            interpreter = Interpreter(modelBuffer)
        } catch (e: Exception) {
            initError = e.message ?: e.toString()
        }
    }

    suspend fun classify(bitmap: Bitmap): Prediction {
        val model = interpreter

        if (model == null) {
            return Prediction(
                label = "Помилка моделі: $initError",
                confidence = 0f
            )
        }

        return try {
            val input = ImagePreprocessor.preprocess(bitmap, inputSize)
            val output = Array(1) { FloatArray(1) }

            model.run(input, output)

            val dangerProbability = output[0][0].coerceIn(0f, 1f)

            if (dangerProbability >= 0.5f) {
                Prediction("Небезпечно", dangerProbability)
            } else {
                Prediction("Безпечно", 1f - dangerProbability)
            }

        } catch (e: Exception) {
            Prediction("Помилка аналізу: ${e.message}", 0f)
        }
    }

    private fun loadModelFile(name: String): ByteBuffer {
        context.assets.open(name).use { input ->
            val bytes = input.readBytes()

            return ByteBuffer
                .allocateDirect(bytes.size)
                .order(ByteOrder.nativeOrder())
                .apply {
                    put(bytes)
                    rewind()
                }
        }
    }
}

object ImagePreprocessor {

    fun preprocess(bitmap: Bitmap, size: Int): ByteBuffer {
        val scaled = Bitmap.createScaledBitmap(bitmap, size, size, true)

        val buffer = ByteBuffer
            .allocateDirect(4 * size * size * 3)
            .order(ByteOrder.nativeOrder())

        val pixels = IntArray(size * size)

        scaled.getPixels(
            pixels,
            0,
            size,
            0,
            0,
            size,
            size
        )

        for (pixel in pixels) {
            val r = ((pixel shr 16 and 0xFF).toFloat() / 127.5f) - 1.0f
            val g = ((pixel shr 8 and 0xFF).toFloat() / 127.5f) - 1.0f
            val b = ((pixel and 0xFF).toFloat() / 127.5f) - 1.0f

            buffer.putFloat(r)
            buffer.putFloat(g)
            buffer.putFloat(b)
        }

        buffer.rewind()
        return buffer
    }
}
