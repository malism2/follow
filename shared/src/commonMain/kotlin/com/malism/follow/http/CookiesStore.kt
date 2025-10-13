package com.malism.follow.http

import com.malism.widget.utils.LocalStore
import com.malism.widget.utils.Logger
import io.ktor.client.plugins.cookies.CookiesStorage
import io.ktor.http.Cookie
import io.ktor.http.Url
import kotlinx.serialization.json.Json

class CookiesStore: CookiesStorage {
    private var cookie: Cookie? = null
    override suspend fun get(requestUrl: Url): List<Cookie> {
        val r = requestUrl.toString()
        if (r.contains("sign-up") || r.contains("sign-in")) {
            return emptyList()
        } else {
            if (cookie == null) {
                try {
                    val c = LocalStore.instance.getString(KEY, "")
                    if (c.isNotEmpty()) {
                        cookie = Json.decodeFromString(c)
                    }
                } catch (e: Throwable) {
                    Logger.d("get cookie", e)
                }
            }
            return listOfNotNull(cookie)
        }
    }

    override suspend fun addCookie(requestUrl: Url, cookie: Cookie) {
        if (cookie.name == COOKIE) {
            this.cookie = cookie
            LocalStore.instance.setString(KEY, Json.encodeToString(cookie))
        }
    }

    override fun close() {

    }

    companion object {
        private const val COOKIE = "__Secure-better-auth.session_token"
        private const val KEY = "cookie_auth"
    }
}