package com.malism.follow.http.response

import com.malism.follow.http.Client
import kotlinx.serialization.Serializable

@Serializable
class Feed(
    val type: String,
    val id: String,
    val title: String,
    val description: String?,
    val siteUrl: String? = null,
    val url: String? = null,
    val image: String? = null,
    val ownerUserId: String? = null,
) {
    val icon get() = image ?: Client.favicon(siteUrl)
}

@Serializable
class Analytics(
    val subscriptionCount: Int? = null,
    val topFeeds: List<Feed>? = null,
)

@Serializable
class Trending(
    val feedId: String,
    val view: Int,
    val feed: Feed,
    val analytics: Analytics?,
)

@Serializable
class FeedDetail(
    val readCount: Int,
    val subscriptionCount: Int,
    val feeds: Feed,
    val entries: List<Entries>?,
    val analytics: Analytics?,
)

@Serializable
class Readability(
    val content: String,
)