package com.example.smartfertilizersystem.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.smartfertilizersystem.viewmodel.*

@Composable
fun FertilizerScreen(factory: FertilizerViewModelFactory) {

    val viewModel: FertilizerViewModel = viewModel(factory = factory)
    val history by viewModel.history.collectAsState(initial = emptyList())
    val result by viewModel.result.collectAsState()

    var tab by remember { mutableStateOf(0) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = 16.dp,
            bottom = 32.dp // ✅ prevents bottom cutoff
        ),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // 🔹 Tabs
        item {
            TabRow(selectedTabIndex = tab) {
                Tab(selected = tab == 0, onClick = { tab = 0 }) {
                    Text("Predict Fertilizer")
                }
                Tab(selected = tab == 1, onClick = { tab = 1 }) {
                    Text("Previous Recommendations")
                }
            }
        }

        // 🔹 Content
        if (tab == 0) {
            item {
                PredictionUI(viewModel, result)
            }
        } else {
            if (history.isEmpty()) {
                item {
                    Text(
                        "No previous recommendations",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            } else {
                items(history) { item ->
                    RecommendationCard(item)
                }
            }
        }
    }
}
