package error404.app.slybrowser.feature.media.data

import android.util.Log
import error404.app.slybrowser.core.common.IoDispatcher
import error404.app.slybrowser.feature.media.data.platform.TwitterSyndicationDataSource
import error404.app.slybrowser.feature.media.domain.model.MediaPage
import error404.app.slybrowser.feature.media.domain.model.MediaPlatform
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Checks whether a page whose URL alone is ambiguous ([error404.app.slybrowser.feature.media.domain.model.MediaPresence.REQUIRES_PAGE_CHECK])
 * has downloadable media. Results are cached via the underlying data source and reused during extraction.
 */
@Singleton
class MediaAvailabilityRepository @Inject internal constructor(
    private val tweets: TwitterSyndicationDataSource,
    @param:IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) {

    /**
     * Returns true/false when the platform reports media availability, or null when undetermined
     * (unsupported platform, logged-out wall, or network failure).
     */
    suspend fun hasDownloadableMedia(page: MediaPage): Boolean? = when (page.platform) {
        MediaPlatform.TWITTER -> withContext(ioDispatcher) {
            try {
                tweets.tweet(page.contentId)?.hasMedia
            } catch (e: IOException) {
                Log.d(TAG, "Tweet lookup failed: ${e.message}")
                null
            }
        }
        else -> null
    }

    private companion object {
        const val TAG = "MediaAvailability"
    }
}
