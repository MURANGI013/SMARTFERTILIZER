package com.example.smartfertilizersystem.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.smartfertilizersystem.viewmodel.FertilizerViewModel

@Composable
fun PredictionUI(
    viewModel: FertilizerViewModel,
    result: String?
) {
    var n by remember { mutableStateOf("") }
    var p by remember { mutableStateOf("") }
    var k by remember { mutableStateOf("") }
    var r by remember { mutableStateOf("") }

    val crops = listOf("Barley", "Rice", "Maize", "Wheat", "Banana")
    var selectedCrop by remember { mutableStateOf(crops[0]) }

    Column {

        InputField("Nitrogen (kg/ha)", n) { n = it }
        InputField("Phosphorus (kg/ha)", p) { p = it }
        InputField("Potassium (kg/ha)", k) { k = it }
        InputField("Rainfall (mm)", r) { r = it }

        Spacer(Modifier.height(12.dp))
        Text("Crop Type")
        Spacer(Modifier.height(4.dp))

        CropDropdown(crops, selectedCrop) { selectedCrop = it }

        Spacer(Modifier.height(20.dp))

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(28.dp),
            onClick = {
                viewModel.predict(
                    n.toFloatOrNull() ?: 0f,
                    p.toFloatOrNull() ?: 0f,
                    k.toFloatOrNull() ?: 0f,
                    r.toFloatOrNull() ?: 0f,
                    selectedCrop
                )
            }
        ) {
            Text("Predict Fertilizer")
        }

        result?.let {
            Spacer(Modifier.height(24.dp))
            RecommendationPreview(
                crop = selectedCrop,
                n = n, p = p, k = k, r = r,
                fertilizer = it
            )
        }
    }
}
