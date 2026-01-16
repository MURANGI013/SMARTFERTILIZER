package com.example.smartfertilizersystem.ui

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.DropdownMenu
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CropDropdown(
    crops: List<String>,
    selected: String,
    onSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    OutlinedButton(
        modifier = Modifier.fillMaxWidth(),
        onClick = { expanded = true }
    ) {
        Text(selected)
    }

    DropdownMenu(
        expanded = expanded,
        onDismissRequest = { expanded = false }
    ) {
        crops.forEach { crop ->
            DropdownMenuItem(
                text = { Text(crop) },
                onClick = {
                    onSelected(crop)
                    expanded = false
                }
            )
        }
    }
}
