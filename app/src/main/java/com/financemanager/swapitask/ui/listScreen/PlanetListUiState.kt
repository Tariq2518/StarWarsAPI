package com.financemanager.swapitask.ui.listScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.financemanager.swapitask.data.models.Planet
import com.financemanager.swapitask.data.repo.PlanetRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.financemanager.swapitask.data.remote.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

data class PlanetListUiState(
    val planets: List<Planet> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class PlanetListViewModel @Inject constructor(
    private val repository: PlanetRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(PlanetListUiState(isLoading = true))
    val uiState: StateFlow<PlanetListUiState> = _uiState.asStateFlow()
    
    init {
        loadPlanets()
    }
    
    fun loadPlanets() {
        viewModelScope.launch {
            _uiState.value = PlanetListUiState(isLoading = true)
            
            when (val result = repository.getAllPlanets()) {
                is Result.Success -> {
                    _uiState.value = PlanetListUiState(
                        planets = result.data,
                        isLoading = false
                    )
                }
                is Result.Error -> {
                    _uiState.value = PlanetListUiState(
                        isLoading = false,
                        error = result.exception.message ?: "Unknown error occurred"
                    )
                }
                else -> {}
            }
        }
    }
}