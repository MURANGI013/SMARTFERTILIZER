package com.example.smartfertilizersystem.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape

@Composable
fun RecommendationPreview(
    crop: String,
    n: String,
    p: String,
    k: String,
    r: String,
    fertilizer: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                text = "Fertilizer Recommendation",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(8.dp))
            Text("Crop: $crop")
            Text("Nitrogen: $n kg/ha")
            Text("Phosphorus: $p kg/ha")
            Text("Potassium: $k kg/ha")
            Text("Rainfall: $r mm")

            Divider(Modifier.padding(vertical = 8.dp))

            Text(
                text = "Recommended Fertilizer: $fertilizer",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
