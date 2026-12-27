package error404.app.slybrowser.feature.settings.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import error404.app.slybrowser.core.display.RefreshRateManager
import error404.app.slybrowser.core.localization.AppLanguage
import error404.app.slybrowser.core.localization.AppLanguageManager
import error404.app.slybrowser.core.storage.AppPreferences
import error404.app.slybrowser.core.storage.AppSettings
import error404.app.slybrowser.core.theme.DEFAULT_THEME_COLOR_ARGB
import error404.app.slybrowser.feature.browser.domain.model.BrowserNavigationBarPosition
import error404.app.slybrowser.feature.browser.domain.model.HomePage
import error404.app.slybrowser.feature.browser.domain.model.SearchEngine
import error404.app.slybrowser.feature.browser.domain.usecase.ResolveHomePageUseCase
import error404.app.slybrowser.ui.theme.AppTheme
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val appPreferences: AppPreferences,
    resolveHomePage: ResolveHomePageUseCase,
    refreshRateManager: RefreshRateManager,
) : ViewModel() {

    val settings: StateFlow<AppSettings?> = appPreferences.settings
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    val selectedSearchEngine: StateFlow<SearchEngine> =
        appPreferences.selectedSearchEngine
            .map(SearchEngine::fromStoredValue)
            .distinctUntilChanged()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SearchEngine.DEFAULT)

    /** The home page choice; null until read from storage. */
    val homePage: StateFlow<HomePage?> = resolveHomePage.homePage
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    val highRefreshRateSupported: Boolean = refreshRateManager.isHighRefreshRateSupported()

    private val _currentLanguage = MutableStateFlow(AppLanguageManager.currentLanguage())
    val currentLanguage: StateFlow<AppLanguage> = _currentLanguage.asStateFlow()

    init {
        viewModelScope.launch {
            appPreferences.languageTag
                .distinctUntilChanged()
                .collect { tag ->
                    val language = AppLanguageManager.fromTag(tag)
                    _currentLanguage.value = language
                    if (AppLanguageManager.currentLanguage() != language) {
                        AppLanguageManager.setLanguageTag(tag)
                    }
                }
        }
    }

    fun setTheme(theme: AppTheme) {
        viewModelScope.launch { appPreferences.setThemeMode(theme.preferenceValue) }
    }

    fun setPureBlack(enabled: Boolean) {
        viewModelScope.launch { appPreferences.setPureBlack(enabled) }
    }

    fun setHighRefreshRate(enabled: Boolean) {
        viewModelScope.launch { appPreferences.setHighRefreshRate(enabled) }
    }

    fun setVideoDownloadButton(enabled: Boolean) {
        viewModelScope.launch { appPreferences.setVideoDownloadButton(enabled) }
    }

    fun setBrowserNavigationBarPosition(position: BrowserNavigationBarPosition) {
        viewModelScope.launch { appPreferences.setBrowserNavigationBarPosition(position.storedValue) }
    }

    fun setSelectedSearchEngine(engine: SearchEngine) {
        viewModelScope.launch { appPreferences.setSelectedSearchEngine(engine.storedValue) }
    }

    fun setHomePage(homePage: HomePage) {
        viewModelScope.launch {
            appPreferences.setHomePageUrl((homePage as? HomePage.Custom)?.url)
        }
    }

    fun setSelectedThemeColor(color: Int) {
        viewModelScope.launch {
            appPreferences.setSelectedThemeColor(color)
            appPreferences.setDynamicColor(color == DEFAULT_THEME_COLOR_ARGB)
        }
    }

    fun setLanguage(language: AppLanguage, onApplied: (() -> Unit)? = null) {
        val wasAlreadySelected = _currentLanguage.value == language
        _currentLanguage.value = language
        viewModelScope.launch {
            if (!wasAlreadySelected) {
                appPreferences.setLanguageTag(language.tag)
            }
            AppLanguageManager.setLanguage(language)
            onApplied?.invoke()
        }
    }
}
