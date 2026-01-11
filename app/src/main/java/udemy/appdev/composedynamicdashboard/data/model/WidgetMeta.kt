package udemy.appdev.composedynamicdashboard.data.model

enum class WidgetType {
    BANNER,
    LIST
}

data class WidgetMeta(
    val type: WidgetType,
    val instanceId: String
)