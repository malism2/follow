package com.malism.follow.http.response

import kotlinx.serialization.Serializable

@Serializable
class UserInfo(
    val id: String,
    val email: String,
    val name: String,
    val image: String?,
    val emailVerified: Boolean,
    val createdAt: String,
    val updatedAt: String,
)

@Serializable
class Login(
    val token: String,
    val user: UserInfo,
)