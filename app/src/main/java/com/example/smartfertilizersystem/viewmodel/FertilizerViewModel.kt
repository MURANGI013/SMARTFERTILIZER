package com.example.smartfertilizersystem.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smartfertilizersystem.InferenceHelper
import com.example.smartfertilizersystem.data.FertilizerDao
import com.example.smartfertilizersystem.data.FertilizerEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FertilizerViewModel(
    private val dao: FertilizerDao,
    private val inferenceHelper: InferenceHelper
) : ViewModel() {

    private val _result = MutableStateFlow<String?>(null)
    val result = _result.asStateFlow()

    val history = dao.getHistory()

    fun predict(
        n: Float,
        p: Float,
        k: Float,
        r: Float,
        crop: String
    ) {
        val cropIndex = inferenceHelper.cropToIndex(crop)
        val index = inferenceHelper.recommendFertilizer(n, p, k, r, cropIndex)
        val fertilizer = inferenceHelper.fertilizers[index]

        _result.value = fertilizer

        viewModelScope.launch {
            dao.insert(
                FertilizerEntity(
                    crop = crop,
                    nitrogen = n,
                    phosphorus = p,
                    potassium = k,
                    rainfall = r,
                    fertilizer = fertilizer
                )
            )
        }
    }
}
