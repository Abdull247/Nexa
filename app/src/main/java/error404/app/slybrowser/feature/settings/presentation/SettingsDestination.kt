package error404.app.slybrowser.feature.settings.presentation

/**
 * Pages of Settings. Carried by [error404.app.slybrowser.ui.navigation.AppRoute.Settings], so it is
 * part of the saved back stack and must stay serializable (an enum is, by default).
 */
enum class SettingsDestination {
    Root,
    General,
    BrowserNavigationPosition,
    CustomizeTheme,
    Language,
    SearchEngine,
    HomePage,
    Updates,
    Changelog,
    About,
    Contributors,
    Licenses,
}
