package com.malism.follow.http

import com.malism.follow.http.response.Login
import com.malism.follow.http.response.UserInfo
import com.malism.widget.utils.LocalStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.serialization.json.Json

object UserRepository {

    private var userInfo: UserInfo? = null

    suspend fun logout() {
        userInfo = null
        LocalStore.instance.remove("userInfo")
    }

    suspend fun userInfo(): UserInfo? {
        if (userInfo == null) {
            try {
                val u = LocalStore.instance.getString("userInfo", "")
                if (u.isNotEmpty()) {
                    userInfo = Json.decodeFromString<UserInfo>(u)
                }
            } catch (e: Throwable) {}
        }
        return userInfo
    }

    fun getUserInfo(): Flow<UserInfo?> = flow {
        emit(userInfo())
    }.flowOn(Dispatchers.IO)

    fun signUp(token: String, email: String, password: String): Flow<Login> = flow {
        val r = API.login(token, email, password, false)
        if (r.user != null) {
            LocalStore.instance.setString("userInfo", Json.encodeToString(r.user))
        }
        emit(r)
    }.flowOn(Dispatchers.IO)

    fun signIn(token: String, email: String, password: String): Flow<Login> = flow {
        val r = API.login(token, email, password, true)
        if (r.user != null) {
            LocalStore.instance.setString("userInfo", Json.encodeToString(r.user))
        }
        emit(r)
    }.flowOn(Dispatchers.IO)
}