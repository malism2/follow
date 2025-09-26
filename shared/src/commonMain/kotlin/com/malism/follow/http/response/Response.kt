package com.malism.follow.http.response

import kotlinx.serialization.Serializable

@Serializable
class Response<T>(
    val code: String? = null,
    val message: String? = null,
    val data: T? = null
)