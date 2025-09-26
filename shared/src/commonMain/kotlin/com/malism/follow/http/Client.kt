package com.malism.follow.http

import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.cookies.HttpCookies
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.cookie
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.HeadersBuilder
import io.ktor.http.ParametersBuilder
import io.ktor.http.URLProtocol
import io.ktor.http.contentType
import io.ktor.http.path
import io.ktor.http.userAgent
import io.ktor.serialization.kotlinx.json.json
import io.ktor.util.reflect.TypeInfo
import kotlinx.serialization.json.Json

object Client {
    private const val UA = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/109.0.0.0 Safari/537.36"

    private const val HOST = "api.folo.is"

    private val client = HttpClient(CIO) {
        install(Logging) {
            level = LogLevel.ALL
            logger = object : Logger {
                override fun log(message: String) {
                    com.malism.widget.utils.Logger.d("http", message)
                }
            }
        }
        install(HttpCookies)
        install(ContentNegotiation) {
            json(Json {
                prettyPrint = true
                isLenient = true
                ignoreUnknownKeys = true
            })
        }
    }

    suspend fun get(path: String, block: (ParametersBuilder) -> Unit): HttpResponse {
//        if (auth) Auth.instance.sync()
        return client.get {
            url {
                protocol = URLProtocol.HTTPS
                host = HOST
                path(path)
                block(parameters)
            }
            headers {
                userAgent(UA)
//                if (auth) {
//                    cookie(name = Auth.COOKIE, value = Auth.instance.token,
//                        domain = HOST,
//                        maxAge = Auth.instance.maxAge, path = "/", secure = true, httpOnly = true)
////                    append("x-session-id", Auth.instance.sessionId)
////                    append("x-client-id", Auth.instance.clientId)
//                }
            }
            contentType(ContentType.Application.Json)
        }
    }

    suspend fun post(path: String, body: Any? = null,
                     bodyType: TypeInfo? = null, block: HeadersBuilder.() -> Unit): HttpResponse {
//        if (auth) Auth.instance.sync()
        return client.post {
            url {
                protocol = URLProtocol.HTTPS
                host = HOST
                path(path)
            }
            headers {
                block(this)
                userAgent(UA)
//                if (auth) {
//                    cookie(name = Auth.COOKIE, value = Auth.instance.token,
//                        domain = HOST,
//                        maxAge = Auth.instance.maxAge, path = "/", secure = true, httpOnly = true)
////                    append("x-session-id", Auth.instance.sessionId)
////                    append("x-client-id", Auth.instance.clientId)
//                }
            }
            contentType(ContentType.Application.Json)
            if (body != null && bodyType != null){
                setBody(body, bodyType)
            }
        }
    }

    suspend fun delete(path: String, body: Any? = null, bodyType: TypeInfo? = null): HttpResponse {
        return client.delete {
            url {
                protocol = URLProtocol.HTTPS
                host = HOST
                path(path)
            }
            headers {
                userAgent(UA)
            }
            contentType(ContentType.Application.Json)
            if (body != null && bodyType != null){
                setBody(body, bodyType)
            }
        }
    }
}