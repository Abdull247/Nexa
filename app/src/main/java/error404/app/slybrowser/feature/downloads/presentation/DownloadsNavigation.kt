package error404.app.slybrowser.feature.downloads.presentation

import androidx.navigation3.runtime.EntryProviderScope
import error404.app.slybrowser.feature.downloads.presentation.screen.DownloadsRoute
import error404.app.slybrowser.feature.downloads.presentation.settings.DownloadLayoutSettingsRoute
import error404.app.slybrowser.feature.downloads.presentation.settings.DownloadSettingsRoute
import error404.app.slybrowser.ui.navigation.AppNavigator
import error404.app.slybrowser.ui.navigation.AppRoute

/** Destinations of the Download Manager. */
enum class DownloadsDestination {
    List,
    Settings,
    Layout,
}

fun EntryProviderScope<AppRoute>.downloadsEntries(navigator: AppNavigator) {
    entry<AppRoute.Downloads> { route ->
        when (route.page) {
            DownloadsDestination.List -> DownloadsRoute(
                onBackClick = navigator::back,
                onSettingsClick = { navigator.navigate(AppRoute.Downloads(DownloadsDestination.Settings)) },
            )
            DownloadsDestination.Settings -> DownloadSettingsRoute(
                onBackClick = navigator::back,
                onDesignClick = { navigator.navigate(AppRoute.Downloads(DownloadsDestination.Layout)) },
            )
            DownloadsDestination.Layout -> DownloadLayoutSettingsRoute(onBackClick = navigator::back)
        }
    }
}
