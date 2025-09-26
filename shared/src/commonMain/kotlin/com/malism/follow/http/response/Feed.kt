package com.malism.follow.http.response

import kotlinx.serialization.Serializable

@Serializable
class Feed(
    val type: String,
    val id: String,
    val title: String,
    val description: String?,
    val siteUrl: String?,
    val url: String?,
    val image: String?,
    val ownerUserId: String?,
)

@Serializable
class Analytics(
    val updatesPerWeek: Int?,
    val subscriptionCount: Int?,
    val independentSubscriptionCount: Int?,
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