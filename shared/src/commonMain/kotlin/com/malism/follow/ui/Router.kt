package com.malism.follow.ui

import kotlinx.serialization.Serializable

object Router {
    const val GRAPH = "feed"
    const val SPLASH = "splash"
    const val HOME = "home"
    const val SUBSCRIPTION = "subscription"
    const val FOUND = "found"
    const val ME = "me"
    const val CATEGORY = "category"
    const val SIGN_IN = "sign_in"
    const val SIGN_UP = "sign_up"
    const val FAVORITE = "favorite"
    const val ME_ABOUT = "me_about"
    const val ME_SETTINGS = "me_settings"



    @Serializable
    class FeedList(
        val title: String = "",
        val view: Int = 0,
        val id: String = "",
        val url: String = "",
        val type: String = ""
    )
    
    @Serializable
    class FeedDetail(val title: String, val id: String)

    @Serializable
    class Discover(val category: String = "", val id: String)
}