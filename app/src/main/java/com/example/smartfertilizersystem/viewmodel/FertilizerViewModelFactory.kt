package com.example.smartfertilizersystem.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.smartfertilizersystem.InferenceHelper
import com.example.smartfertilizersystem.data.FertilizerDao

class FertilizerViewModelFactory(
    private val dao: FertilizerDao,
    private val inferenceHelper: InferenceHelper
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FertilizerViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FertilizerViewModel(dao, inferenceHelper) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
