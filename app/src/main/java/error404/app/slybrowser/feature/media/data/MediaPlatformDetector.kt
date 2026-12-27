package error404.app.slybrowser.feature.media.data

import error404.app.slybrowser.feature.media.domain.model.MediaPlatform
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull

object MediaPlatformDetector {
    private val urlRegex = Regex("https?://\\S+", RegexOption.IGNORE_CASE)

    fun extractFirstUrl(text: String): String? = urlRegex.find(text)
        ?.value
        ?.trimEnd('.', ',', ';', ':', ')', ']', '}', '>', '"', '\'')

    fun detect(url: String?): MediaPlatform = MediaPlatform.fromHost(url?.toHttpUrlOrNull()?.host)
}
