package com.malism.follow.http.request

import kotlinx.serialization.Serializable

@Serializable
class EntriesRequest(
    val view: Int = 0,
    val publishedAfter: String? = null,
    val feedIdList: List<String>? = null
)