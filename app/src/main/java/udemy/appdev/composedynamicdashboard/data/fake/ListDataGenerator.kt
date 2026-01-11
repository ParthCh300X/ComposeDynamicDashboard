package udemy.appdev.composedynamicdashboard.data.fake

import kotlinx.coroutines.delay
import udemy.appdev.composedynamicdashboard.data.model.ListWidgetConfig

object ListDataGenerator {

    suspend fun getListData(instanceId: String): List<ListWidgetConfig> {
        delay(1200) // simulate network delay

        if (instanceId == "error") {
            throw IllegalStateException("Fake error occurred")
        }

        return List(10) {
            ListWidgetConfig(
                name = "Item $it",
                surname = "From $instanceId"
            )
        }
    }
}