package udemy.appdev.composedynamicdashboard.ui.banner

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun BannerWidget(instanceId: String) {

    val viewModel: BannerViewModel = viewModel(
        factory = BannerViewModelFactory(instanceId)
    )

    LazyRow {
        items(viewModel.uiState.banners) { banner ->
            Card(
                modifier = Modifier.padding(8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = banner.title)
                    Text(text = banner.subtitle)
                }
            }
        }
    }
}
