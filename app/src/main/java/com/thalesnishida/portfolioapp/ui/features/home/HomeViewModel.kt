package com.thalesnishida.portfolioapp.ui.features.home

import kotlinx.coroutines.flow.StateFlow

interface HomeViewModel {
    val uiState: StateFlow<HomeUiState>
}