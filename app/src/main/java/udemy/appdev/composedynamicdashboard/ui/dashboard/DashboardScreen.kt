package udemy.appdev.composedynamicdashboard.ui.dashboard

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import udemy.appdev.composedynamicdashboard.data.model.WidgetType
import udemy.appdev.composedynamicdashboard.ui.banner.BannerWidget
import udemy.appdev.composedynamicdashboard.ui.list.ListWidget

@Composable
fun DashboardScreen() {

    val viewModel: DashboardViewModel = viewModel()

    // Dashboard owns vertical scrolling.
    // Widgets themselves are non-scrollable and fully data-driven.
    LazyColumn(
        modifier = Modifier.padding(vertical = 8.dp)
    ) {
        items(
            items = viewModel.widgets,
            key = { it.instanceId } // 🔑 stable identity per widget instance
        ) { widget ->
            when (widget.type) {
                WidgetType.BANNER -> BannerWidget(widget.instanceId)
                WidgetType.LIST -> ListWidget(widget.instanceId)
            }
        }
    }
}
