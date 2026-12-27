package error404.app.slybrowser.feature.update.data

import error404.app.slybrowser.feature.update.domain.model.ReleaseHistoryEntry
import error404.app.slybrowser.feature.update.domain.model.UpdateInstallationMode
import error404.app.slybrowser.feature.update.domain.model.ReleaseInfo

interface UpdateRepository {
    suspend fun getInstallableReleases(
        includePrereleases: Boolean = false,
        installationMode: UpdateInstallationMode = UpdateInstallationMode.MainApp,
    ): List<ReleaseInfo>
    suspend fun getReleases(includePrereleases: Boolean = false): List<ReleaseHistoryEntry>
}
