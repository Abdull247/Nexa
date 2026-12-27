package error404.app.slybrowser.feature.media.data.platform

import error404.app.slybrowser.feature.media.domain.model.MediaPlatform
import error404.app.slybrowser.feature.media.domain.model.ExtractionResult

/**
 * Extracts downloadable media for one [platform].
 *
 * Implementations are called on an IO dispatcher by `VideoExtractor`, which
 * also maps their exceptions: throw `ExtractionException` for expected
 * failures; `IOException`s are reported as network failures.
 */
internal interface PlatformVideoExtractor {
    val platform: MediaPlatform
    suspend fun extract(url: String): ExtractionResult
}
