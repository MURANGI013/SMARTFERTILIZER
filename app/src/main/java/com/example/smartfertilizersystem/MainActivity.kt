package com.example.smartfertilizersystem

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import ai.onnxruntime.OrtEnvironment
import ai.onnxruntime.OrtSession
import com.example.smartfertilizersystem.data.FertilizerDatabase
import com.example.smartfertilizersystem.ui.FertilizerScreen
import com.example.smartfertilizersystem.ui.theme.SmartFertilizerTheme
import com.example.smartfertilizersystem.viewmodel.FertilizerViewModelFactory

class MainActivity : ComponentActivity() {

    private lateinit var env: OrtEnvironment
    private lateinit var session: OrtSession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ Load ONNX model safely
        try {
            env = OrtEnvironment.getEnvironment()

            val modelBytes = assets.open("fertilizer_model.onnx").use {
                it.readBytes()
            }

            session = env.createSession(modelBytes)
        } catch (e: Exception) {
            e.printStackTrace()
            finish() // stop app if model fails to load
            return
        }

        val inferenceHelper = InferenceHelper(env, session)

        // ✅ Room database
        val db = FertilizerDatabase.get(this)

        setContent {
            SmartFertilizerTheme {
                FertilizerScreen(
                    factory = FertilizerViewModelFactory(
                        db.dao(),
                        inferenceHelper
                    )
                )
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        // ✅ Prevent memory leaks
        session.close()
        env.close()
    }
}
