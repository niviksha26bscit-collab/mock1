package com.carevia.app.data.bookmarks

import android.content.Context

/**
 * Persists bookmarked rights, schemes, laws, and legal categories locally
 * using private SharedPreferences.
 */
class BookmarkManager(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getBookmarkedIds(): Set<String> {
        return prefs.getStringSet(KEY_BOOKMARKS, emptySet())?.toSet() ?: emptySet()
    }

    fun toggleBookmark(bookmarkKey: String): Set<String> {
        val updated = getBookmarkedIds().toMutableSet()
        if (!updated.add(bookmarkKey)) {
            updated.remove(bookmarkKey)
        }
        prefs.edit().putStringSet(KEY_BOOKMARKS, updated).apply()
        return updated
    }

    companion object {
        private const val PREFS_NAME = "carevia_bookmarks_prefs"
        private const val KEY_BOOKMARKS = "saved_bookmark_keys"

        fun keyForFeaturedRight(id: String) = "right:$id"
        fun keyForSeniorRight(id: String) = "senior_right:$id"
        fun keyForIndianLaw(id: String) = "law:$id"
        fun keyForCategory(id: String) = "category:$id"
        fun keyForScheme(id: String) = "scheme:$id"
    }
}
