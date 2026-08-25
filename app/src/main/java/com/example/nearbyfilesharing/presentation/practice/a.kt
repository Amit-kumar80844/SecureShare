package com.example.nearbyfilesharing.presentation.practice

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.example.nearbyfilesharing.domain.PracticeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


sealed interface PracticeUiState {

    data object Loading : PracticeUiState

    data class Success(
        val data: List<String>
    ) : PracticeUiState

    data class Error(
        val message: String
    ) : PracticeUiState
}


@HiltViewModel
class PracticeViewModel @Inject constructor(
    private val repository: PracticeRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<PracticeUiState>(
        PracticeUiState.Loading
    )

    val uiState: StateFlow<PracticeUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }
     private val scope = CoroutineScope(Dispatchers.IO)
    private fun loadData() {
        scope.launch {
            _uiState.value = PracticeUiState.Loading
            try {
                val data = repository.getData()

                _uiState.value = PracticeUiState.Success(data)
            } catch (e: Exception) {
                _uiState.value = PracticeUiState.Error(
                    e.message ?: "Something went wrong"
                )
            }
        }
    }

    fun refresh() {
        loadData()
    }

    fun clearError() {
        _uiState.value = PracticeUiState.Loading
    }
}


@Composable
fun PracticeScreen(
    viewModel: PracticeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    when (val state = uiState) {

        PracticeUiState.Loading -> {
            CircularProgressIndicator()
        }

        is PracticeUiState.Success -> {
            Text(
                text = state.data.joinToString()
            )
        }

        is PracticeUiState.Error -> {
            Text(
                text = state.message
            )
        }
    }
}