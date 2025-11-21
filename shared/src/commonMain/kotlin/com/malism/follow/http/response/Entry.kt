package com.malism.follow.http.response

import kotlinx.serialization.Serializable


@Serializable
class Attachment(
    val url: String,
    val mime_type: String,
    val size_in_bytes: Long? = null,
    val duration_in_seconds: Long? = null,
) {

    fun getType() = when {
        mime_type.startsWith("video", true) -> 3
        mime_type.startsWith("audio", true) -> 2
        else -> 0
    }
}

@Serializable
class Media(
    val url: String,
    val type: String,
    val width: Int? = null,
    val height: Int? = null,
)

@Serializable
class Entry(
    val id: String,
    val title: String,
    val url: String,
    val content: String? = null,
    val description: String? = null,
    val guid: String?,
    val author: String?,
    val authorUrl: String?,
    val authorAvatar: String?,
    val publishedAt: String?,
    val categories: List<String>? = null,
    val media: List<Media>? = null,
    val attachments: List<Attachment>? = null
)

@Serializable
class Entries(
    val read: Boolean? = null,
    val view: Int? = null,
    val from: List<String>? = null,
    val entries: Entry?,
    val feeds: Feed?
)