package udemy.appdev.composedynamicdashboard.ui.banner

import androidx.lifecycle.ViewModel
import udemy.appdev.composedynamicdashboard.data.fake.BannerDataGenerator

class BannerViewModel(instanceId: String) : ViewModel() {

    val uiState = BannerUiState(
        banners = BannerDataGenerator.getBanners(instanceId)
    )
}