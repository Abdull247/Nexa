package error404.app.slybrowser.feature.settings.presentation

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumFlexibleTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import error404.app.slybrowser.R
import error404.app.slybrowser.feature.browser.domain.model.BrowserNavigationBarPosition
import error404.app.slybrowser.feature.browser.domain.model.HomePage
import error404.app.slybrowser.feature.browser.presentation.iconRes
import error404.app.slybrowser.feature.browser.presentation.labelRes
import error404.app.slybrowser.ui.adaptive.rememberAdaptiveLayoutInfo
import error404.app.slybrowser.ui.components.settings.ExpressiveListIcon
import error404.app.slybrowser.ui.components.settings.ListSection
import error404.app.slybrowser.ui.components.settings.SettingsListItem
import error404.app.slybrowser.ui.components.settings.SettingsLoadingContent
import error404.app.slybrowser.ui.components.settings.SwitchSettingsItem
import error404.app.slybrowser.ui.icons.ArrowBackFilled
import error404.app.slybrowser.ui.icons.Download
import error404.app.slybrowser.ui.icons.Globe
import error404.app.slybrowser.ui.icons.Home
import error404.app.slybrowser.ui.icons.Language
import error404.app.slybrowser.ui.icons.Palette
import error404.app.slybrowser.ui.icons.Search
import error404.app.slybrowser.ui.icons.Speed
import error404.app.slybrowser.ui.icons.Toolbar

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun GeneralSettingsScreen(
    onBackClick: () -> Unit,
    onNavigationPositionClick: () -> Unit,
    onCustomizeThemeClick: () -> Unit,
    onLanguageClick: () -> Unit,
    onSearchEngineClick: () -> Unit,
    onHomePageClick: () -> Unit,
    viewModel: SettingsViewModel,
) {
    val adaptiveInfo = rememberAdaptiveLayoutInfo()
    val settings by viewModel.settings.collectAsStateWithLifecycle()
    val currentLanguage by viewModel.currentLanguage.collectAsStateWithLifecycle()
    val selectedSearchEngine by viewModel.selectedSearchEngine.collectAsStateWithLifecycle()
    val homePage by viewModel.homePage.collectAsStateWithLifecycle()
    val loadedSettings = settings
    val navigationBarPosition = BrowserNavigationBarPosition.fromStoredValue(
        loadedSettings?.browserNavigationBarPosition ?: BrowserNavigationBarPosition.Bottom.storedValue
    )
    val scrollState = rememberScrollState()
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(
        canScroll = { scrollState.canScrollBackward || scrollState.canScrollForward }
    )

    val animatedSurfaceColor = animateColorAsState(
        targetValue = MaterialTheme.colorScheme.surface,
        animationSpec = MaterialTheme.motionScheme.defaultEffectsSpec(),
        label = "surface",
    ).value

    Scaffold(
        topBar = {
            MediumFlexibleTopAppBar(
                title = { Text(stringResource(R.string.general)) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = ArrowBackFilled,
                            contentDescription = stringResource(R.string.back),
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = animatedSurfaceColor,
                    scrolledContainerColor = animatedSurfaceColor,
                ),
                scrollBehavior = scrollBehavior,
            )
        },
        containerColor = animatedSurfaceColor,
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
    ) { paddingValues ->
        if (loadedSettings == null) {
            SettingsLoadingContent(modifier = Modifier.padding(paddingValues))
            return@Scaffold
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            ListSection(
                modifier = Modifier.widthIn(max = adaptiveInfo.listMaxWidth),
                title = stringResource(R.string.experience),
                leadingContent = {
                    Icon(
                        Speed,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                },
            ) {
                SettingsListItem(
                    headlineContent = stringResource(R.string.navigation_bar_position),
                    supportingContent = stringResource(
                        when (navigationBarPosition) {
                            BrowserNavigationBarPosition.Bottom -> R.string.navigation_bar_position_bottom
                            BrowserNavigationBarPosition.Top -> R.string.navigation_bar_position_top
                        }
                    ),
                    leadingContent = { ExpressiveListIcon(icon = Toolbar) },
                    onClick = onNavigationPositionClick,
                )
                SwitchSettingsItem(
                    headlineContent = stringResource(R.string.enable_high_refresh_rate),
                    supportingContent = if (viewModel.highRefreshRateSupported) {
                        stringResource(R.string.enable_high_refresh_rate_description)
                    } else {
                        stringResource(R.string.high_refresh_rate_unsupported)
                    },
                    checked = loadedSettings.highRefreshRate && viewModel.highRefreshRateSupported,
                    enabled = viewModel.highRefreshRateSupported,
                    onCheckedChange = viewModel::setHighRefreshRate,
                )
                SettingsListItem(
                    headlineContent = stringResource(R.string.customize_theme),
                    supportingContent = stringResource(R.string.customize_theme_description),
                    leadingContent = { ExpressiveListIcon(icon = Palette) },
                    onClick = onCustomizeThemeClick,
                )
            }

            ListSection(
                modifier = Modifier.widthIn(max = adaptiveInfo.listMaxWidth),
                title = stringResource(R.string.search),
                leadingContent = {
                    Icon(
                        Search,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                },
            ) {
                SettingsListItem(
                    headlineContent = stringResource(R.string.search_engine),
                    supportingContent = stringResource(selectedSearchEngine.labelRes),
                    leadingContent = { ExpressiveListIcon(painter = painterResource(selectedSearchEngine.iconRes)) },
                    onClick = onSearchEngineClick,
                )
            }

            ListSection(
                modifier = Modifier.widthIn(max = adaptiveInfo.listMaxWidth),
                title = stringResource(R.string.browsing),
                leadingContent = {
                    Icon(
                        Globe,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                },
            ) {
                SettingsListItem(
                    headlineContent = stringResource(R.string.home_page),
                    supportingContent = when (val page = homePage) {
                        is HomePage.Custom -> page.url
                        HomePage.SearchEngineHome, null -> stringResource(R.string.home_page_search_engine)
                    },
                    leadingContent = { ExpressiveListIcon(icon = Home) },
                    onClick = onHomePageClick,
                )
            }

            ListSection(
                modifier = Modifier.widthIn(max = adaptiveInfo.listMaxWidth),
                title = stringResource(R.string.downloads),
                leadingContent = {
                    Icon(
                        Download,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                },
            ) {
                SwitchSettingsItem(
                    headlineContent = stringResource(R.string.video_download_button),
                    supportingContent = stringResource(R.string.video_download_button_description),
                    checked = loadedSettings.videoDownloadButton,
                    onCheckedChange = viewModel::setVideoDownloadButton,
                )
            }

            ListSection(
                modifier = Modifier.widthIn(max = adaptiveInfo.listMaxWidth),
                title = stringResource(R.string.language),
                leadingContent = {
                    Icon(
                        Language,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                },
            ) {
                SettingsListItem(
                    headlineContent = stringResource(R.string.app_language),
                    supportingContent = currentLanguage.nativeName ?: stringResource(currentLanguage.labelRes),
                    leadingContent = { ExpressiveListIcon(icon = Language) },
                    onClick = onLanguageClick,
                )
            }
        }
    }
}
