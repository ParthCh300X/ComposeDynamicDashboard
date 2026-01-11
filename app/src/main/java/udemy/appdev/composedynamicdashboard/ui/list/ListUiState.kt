package udemy.appdev.composedynamicdashboard.ui.list

import udemy.appdev.composedynamicdashboard.data.model.ListWidgetConfig

sealed class ListUiState {
    object Loading : ListUiState()
    data class Success(val items: List<ListWidgetConfig>) : ListUiState()
    data class Error(val message: String) : ListUiState()
}