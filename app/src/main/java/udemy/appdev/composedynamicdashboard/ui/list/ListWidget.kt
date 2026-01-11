package udemy.appdev.composedynamicdashboard.ui.list

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ListWidget(instanceId: String) {

    val viewModel: ListViewModel = viewModel(
        factory = ListViewModelFactory(instanceId)
    )

    when (val state = viewModel.uiState.collectAsState().value) {
        is ListUiState.Loading -> Text("Loading…")
        is ListUiState.Success -> {
            Column {
                state.items.forEach {
                    Text(text = "${it.name} ${it.surname}")
                }
            }
        }
        is ListUiState.Error -> Text(text = state.message)
    }
}

