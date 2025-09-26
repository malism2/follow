package com.malism.follow.http

import com.malism.widget.utils.LocalStore
import kotlin.random.Random

class Auth {
    var token: String = ""
        private set
    var sessionId: String = ""
        private set
    var clientId: String = ""
        private set
    var maxAge: Int = 0
        private set

    suspend fun sync() {
        if (token.isEmpty()) {
            token = LocalStore.instance.getString("session_token", "")
            sessionId = LocalStore.instance.getString("session_id", "")
            clientId = LocalStore.instance.getString("client_id", "")
            maxAge = LocalStore.instance.getInt("max_age", 0)
        }
    }

    suspend fun clean() {
        token = ""
        sessionId = ""
        clientId = ""
        LocalStore.instance.remove("session_token", "session_id", "client_id")
    }

    suspend fun setMaxAge(maxAge: Int) {
        this.maxAge = maxAge
        LocalStore.instance.setInt("max_age", maxAge)
    }

    suspend fun setToken(sessionToken: String) {
        token = sessionToken
        sessionId = uuid()
        clientId = uuid()
        LocalStore.instance.setString("session_token", token)
        LocalStore.instance.setString("session_id", sessionId)
        LocalStore.instance.setString("client_id", clientId)
    }

    fun uuid(): String {
        // UUID v4 模板，固定格式为 8-4-4-4-12 结构
        val template = "xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx"

        // 构建字符串结果
        return buildString {
            for (c in template) {
                when (c) {
                    'x' -> {
                        // 生成 0-15 的随机数，转换为十六进制字符
                        val r = Random.nextInt(16)
                        append(r.toString(16))
                    }
                    'y' -> {
                        // 生成 8-11 之间的数（对应十六进制 8-b）
                        val r = Random.nextInt(4) // 0-3
                        val value = 8 + r
                        append(value.toString(16))
                    }
                    else -> {
                        // 连字符直接保留
                        append(c)
                    }
                }
            }
        }
    }

    companion object {
        const val COOKIE = "__Secure-better-auth.session_token"
        const val MAXAGE = "Max-Age"
        val instance = Auth()
    }
}