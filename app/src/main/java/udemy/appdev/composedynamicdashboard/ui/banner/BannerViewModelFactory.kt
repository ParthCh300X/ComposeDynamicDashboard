package udemy.appdev.composedynamicdashboard.ui.banner

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class BannerViewModelFactory(
    private val instanceId: String
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return BannerViewModel(instanceId) as T
    }
}