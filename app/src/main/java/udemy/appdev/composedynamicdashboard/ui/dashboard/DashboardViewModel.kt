package udemy.appdev.composedynamicdashboard.ui.dashboard

import androidx.lifecycle.ViewModel
import udemy.appdev.composedynamicdashboard.data.model.WidgetMeta
import udemy.appdev.composedynamicdashboard.data.model.WidgetType

class DashboardViewModel : ViewModel() {

    val widgets = listOf(
        WidgetMeta(WidgetType.BANNER, "pokemon"),
        WidgetMeta(WidgetType.BANNER, "cars"),
        WidgetMeta(WidgetType.LIST, "movies"),
        WidgetMeta(WidgetType.LIST, "shows")
    )
}