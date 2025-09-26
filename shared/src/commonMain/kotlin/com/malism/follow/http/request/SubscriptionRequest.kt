package com.malism.follow.http.request

import kotlinx.serialization.Serializable

@Serializable
class SubscriptionRequest(
    val feedId: String,
    val isPrivate: Boolean,
    val type: String,
    val url: String,
    val userId: String,
    val view: Int,
)

@Serializable
class UnSubscriptRequest(
    val feedIdList: List<String>,
)