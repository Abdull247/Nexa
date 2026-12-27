package error404.app.slybrowser.feature.update.presentation

import error404.app.slybrowser.feature.update.domain.model.ReleaseHistoryEntry

sealed interface ChangelogsUiState {
    data object Loading : ChangelogsUiState
    data class Error(val message: String?) : ChangelogsUiState
    data class Loaded(val releases: List<ReleaseHistoryEntry>) : ChangelogsUiState
}
