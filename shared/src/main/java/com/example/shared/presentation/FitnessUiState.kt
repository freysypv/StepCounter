package com.example.shared.presentation


import com.example.shared.model.FitnessData

class FitnessUiState (
    val fitnessData: FitnessData = FitnessData(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)