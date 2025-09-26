package com.malism.follow.http.response

import kotlinx.serialization.Serializable

@Serializable
class Subscription(
    val feedId: String,
    val view: Int,
    val category: String?,
    val title: String?,
    val createdAt: String?,
    val isPrivate: Boolean?,
    val hideFromTimeline: Boolean?,
    val feeds: Feed
)