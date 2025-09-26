package com.malism.follow.http

import com.malism.follow.http.request.SignUpRequest
import com.malism.follow.http.response.Login
import com.malism.follow.http.response.UserInfo
import com.malism.widget.utils.LocalStore
import io.ktor.client.call.body
import io.ktor.util.reflect.typeInfo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.serialization.json.Json

object UserRepository {

    suspend fun getUserInfo(): Flow<UserInfo?> = flow {
        val u = LocalStore.instance.getString("userInfo", "")
        emit(if (u.isEmpty()) null else Json.decodeFromString<UserInfo>(u))
    }.flowOn(Dispatchers.IO)

    // https://api.hcaptcha.com/getcaptcha/f5324fa4-91a0-4c72-840e-001220a6ebda
    // need app-check
    // {"code":1007,"message":"Captcha verification failed"}
    // https://firebase.google.com/docs/app-check/android/play-integrity-provider?hl=zh-cn
    // https://api.folo.is/better-auth/sign-up/email
    // {"token":"WXRrmF2pssFbMe3QBS5dbSN0WUwStp5N","user":{"id":"195420588632997888","email":"ufdtrru@gmail.com","name":"ufdtrru","image":null,"emailVerified":false,"createdAt":"2025-09-29T09:35:14.068Z","updatedAt":"2025-09-29T09:35:14.068Z"}}
    suspend fun signUp(token: String, email: String, password: String): Flow<Login> = flow {
        val r = login("/better-auth/sign-up/email", token, email, password)
        emit(r)
    }.flowOn(Dispatchers.IO)

    // https://api.folo.is/better-auth/sign-in/email
    suspend fun signIn(token: String, email: String, password: String): Flow<Login> = flow {
        val r = login("/better-auth/sign-in/email", token, email, password)
        emit(r)
    }.flowOn(Dispatchers.IO)

    private suspend fun login(api: String, token: String, email: String, password: String): Login {
        val req = SignUpRequest(email, email.substringBefore("@"), password)
        val r = Client.post(api, req, typeInfo<SignUpRequest>()) {
            append("x-token", "hc:${token}")
        }.body<Login>()
//        val cookie = r.setCookie().find { it.name == COOKIE }
//        r.setCookie().forEach {
//            if (it.name == COOKIE) {
//                Auth.instance.setToken(it.value)
//            } else if (it.name == MAXAGE) {
//                Auth.instance.setMaxAge(it.value.toInt())
//            }
//        }
//        if (cookie != null) {
//            Logger.d("http", "save cookie ${cookie.value}")
//            Auth.instance.setToken(cookie.value)
//        }
        if (r.user != null) {
            LocalStore.instance.setString("userInfo", Json.encodeToString(r.user))
        }
        return r
    }

    // https://api.folo.is/status/configs
    suspend fun config() {
        Client.get("/status/configs") {}
    }

    // https://api.folo.is/better-auth/get-session
    suspend fun getSession() {
        Client.get("better-auth/get-session") { }
    }
}