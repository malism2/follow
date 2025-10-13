package com.malism.follow.http.response

import kotlinx.serialization.Serializable

@Serializable
class Route(
    val name: String,
    val categories: List<String>? = null,
    val maintainers: List<String>? = null,
)

@Serializable
class RssHub(
    val name: String,
    val url: String? = null,
    val routes: Map<String, Route>? = null,
)