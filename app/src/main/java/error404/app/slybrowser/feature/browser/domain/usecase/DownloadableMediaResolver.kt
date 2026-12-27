package error404.app.slybrowser.feature.browser.domain.usecase

import error404.app.slybrowser.feature.browser.domain.model.PageMediaProbeResult
import error404.app.slybrowser.feature.media.domain.model.MediaPage
import error404.app.slybrowser.feature.media.domain.model.MediaPresence

/**
 * Decides whether a classified page offers downloadable media, using the platform report when
 * available and otherwise the in-page probe for the exact content key.
 */
fun resolveDownloadableMedia(
    page: MediaPage?,
    probe: PageMediaProbeResult?,
    platformReport: Boolean?,
): Boolean {
    page ?: return false
    return when (page.presence) {
        MediaPresence.GUARANTEED -> true
        MediaPresence.REQUIRES_PAGE_CHECK -> platformReport ?: when (probe) {
            PageMediaProbeResult.Unavailable -> true
            is PageMediaProbeResult.Reported -> probe.hasMedia && probe.contentKey == page.contentKey
            null -> false
        }
    }
}
