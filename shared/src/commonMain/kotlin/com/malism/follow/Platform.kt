package com.malism.follow

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform