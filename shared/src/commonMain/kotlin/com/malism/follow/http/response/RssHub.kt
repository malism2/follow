package com.malism.follow.http.response

import kotlinx.serialization.Serializable

@Serializable
class Route(
    val path: String,
    val example: String?,
    val name: String,
    val location: String?,
    val categories: List<String>?,
    val maintainers: List<String>?,
)

@Serializable
class RssHub(
    val name: String,
    val url: String,
    val description: String,
    val lang: String,
    val routes: Map<String, Route>?
)