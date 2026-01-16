package com.example.smartfertilizersystem

import ai.onnxruntime.OnnxTensor
import ai.onnxruntime.OrtEnvironment
import ai.onnxruntime.OrtSession
import java.nio.FloatBuffer

class InferenceHelper(
    private val env: OrtEnvironment,
    private val session: OrtSession
) {

    // MUST match model output labels order
    val fertilizers = listOf(
        "Urea",
        "DAP",
        "MOP",
        "CAN",
        "NPK"
    )

    // MUST match training dataset crop encoding
    private val crops = listOf(
        "Barley",
        "Rice",
        "Maize",
        "Wheat",
        "Banana"
    )

    fun cropToIndex(crop: String): Int {
        val index = crops.indexOf(crop)
        return if (index >= 0) index else 0
    }

    fun recommendFertilizer(
        n: Float,
        p: Float,
        k: Float,
        r: Float,
        cropIndex: Int
    ): Int {

        val inputName = session.inputNames.first()

        // Create FloatBuffer (REQUIRED for Android ONNX)
        val inputBuffer = FloatBuffer.allocate(5)
        inputBuffer.put(n)
        inputBuffer.put(p)
        inputBuffer.put(k)
        inputBuffer.put(r)
        inputBuffer.put(cropIndex.toFloat())
        inputBuffer.rewind()

        val inputShape = longArrayOf(1, 5)

        val inputTensor = OnnxTensor.createTensor(
            env,
            inputBuffer,
            inputShape
        )

        val result = session.run(mapOf(inputName to inputTensor))

        val output = result[0].value as Array<FloatArray>
        val scores = output[0]

        // Return index of highest probability
        return scores.indices.maxByOrNull { scores[it] } ?: 0
    }
}
