package error404.app.slybrowser.feature.bookmarks.domain.model

import error404.app.slybrowser.core.text.limitCodePoints

/** User-editable bookmark and folder title limit, measured in Unicode code points. */
const val MAX_BOOKMARK_TITLE_CODE_POINTS = 100

fun String.limitBookmarkTitle(): String = limitCodePoints(MAX_BOOKMARK_TITLE_CODE_POINTS)
