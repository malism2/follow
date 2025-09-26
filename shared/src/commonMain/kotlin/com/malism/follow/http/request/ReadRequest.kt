package com.malism.follow.http.request

import kotlinx.serialization.Serializable

@Serializable
class ReadRequest(
    val entryIds: List<String>?
)

@Serializable
class ReadAllRequest(
    val feedIdList: List<String>,
    val excludePrivate: Boolean = false
)
