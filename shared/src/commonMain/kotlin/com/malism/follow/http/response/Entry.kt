package com.malism.follow.http.response

import kotlinx.serialization.Serializable

@Serializable
class Media(
    val url: String,
    val type: String,
    val width: Int,
    val height: Int,
)

@Serializable
class Entry(
    val id: String,
    val title: String,
    val url: String,
    val content: String? = null,
    val description: String,
    val guid: String?,
    val author: String,
    val authorUrl: String?,
    val authorAvatar: String?,
    val publishedAt: String?,
    val categories: List<String>?,
    val media: List<Media>?,
)

@Serializable
class Entries(
    val read: Boolean,
    val view: Int,
    val from: List<String>?,
    val entries: Entry?,
    val feeds: Feed?
)