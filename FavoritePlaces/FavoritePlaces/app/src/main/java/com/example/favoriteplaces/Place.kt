package com.example.favoriteplaces

data class Place(val title: String, val imageRes: Int, val type: Int, var isFavorite: Boolean = false) {
    companion object {
        const val TYPE_NORMAL = 0
        const val TYPE_FEATURED = 1
    }
}
