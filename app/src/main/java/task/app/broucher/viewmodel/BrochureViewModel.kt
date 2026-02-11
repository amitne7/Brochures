package task.app.broucher.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import task.app.broucher.domain.GetFilteredBrochures
import task.app.broucher.data.model.Brochure
import task.app.broucher.data.network.NetworkResult

import javax.inject.Inject

@HiltViewModel
class BrochureViewModel @Inject constructor(
    private val getFilteredBrochures: GetFilteredBrochures
) : ViewModel() {

    // UI state exposed as StateFlow
    private val _uiState =
        MutableStateFlow<NetworkResult<List<Brochure>>>(NetworkResult.Loading)
    val uiState: StateFlow<NetworkResult<List<Brochure>>> = _uiState.asStateFlow()

    // Distance filter state
    private val _distanceFilter = MutableStateFlow(false)
    val distanceFilter: StateFlow<Boolean> = _distanceFilter

    // Toggle filter and reload brochures
    fun toggleDistanceFilter() {
        _distanceFilter.value = !_distanceFilter.value
        loadBrochures()
    }

    init {
        loadBrochures() // Load initial data
    }

    private fun loadBrochures() {
        viewModelScope.launch {
            _uiState.value = NetworkResult.Loading
            val result = getFilteredBrochures(_distanceFilter.value)
            _uiState.value = result
        }
    }
}