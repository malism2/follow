package com.malism.follow.ui

import kotlinx.serialization.Serializable

object Router {
    const val SPLASH = "splash"
    const val HOME = "home"
    const val SUBSCRIPTION = "subscription"
    const val FOUND = "found"
    const val ME = "me"
    const val SIGN_IN = "sign_in"
    const val SIGN_UP = "sign_up"

    @Serializable
    class FeedList(val view: Int, val id: String, val follow: Boolean)
    
    @Serializable
    class FeedDetail(val id: String)
}