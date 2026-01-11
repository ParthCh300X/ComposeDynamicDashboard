package udemy.appdev.composedynamicdashboard.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import udemy.appdev.composedynamicdashboard.data.fake.ListDataGenerator

class ListViewModel(private val instanceId: String) : ViewModel() {

    private val _uiState = MutableStateFlow<ListUiState>(ListUiState.Loading)
    val uiState: StateFlow<ListUiState> = _uiState

    init {
        fetchData()
    }

    private fun fetchData() {
        viewModelScope.launch {
            try {
                val data = ListDataGenerator.getListData(instanceId)
                _uiState.value = ListUiState.Success(data)
            } catch (e: Exception) {
                _uiState.value = ListUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}