package com.malism.follow.http.request

import kotlinx.serialization.Serializable

@Serializable
class SignUpRequest(
    val email: String,
    val name: String,
    val password: String,
)