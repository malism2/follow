package com.malism.follow.http

import com.malism.follow.http.request.EntriesRequest
import com.malism.follow.http.request.ReadAllRequest
import com.malism.follow.http.request.ReadRequest
import com.malism.follow.http.request.SignUpRequest
import com.malism.follow.http.request.SubscriptionRequest
import com.malism.follow.http.request.UnSubscriptRequest
import com.malism.follow.http.response.Analytics
import com.malism.follow.http.response.Entries
import com.malism.follow.http.response.FeedDetail
import com.malism.follow.http.response.Login
import com.malism.follow.http.response.Readability
import com.malism.follow.http.response.Response
import com.malism.follow.http.response.RssHub
import com.malism.follow.http.response.Subscription
import com.malism.follow.http.response.Trending
import com.malism.widget.utils.LocalStore
import io.ktor.client.call.body
import io.ktor.util.reflect.typeInfo
import kotlinx.serialization.json.Json

object API {

    // https://api.folo.is/trending/feeds?language=eng&limit=20
    // view: null 全部, 0 文章，1 社交媒体， 2 图片， 3 视频， 4 音频， 5 通知
    // lan: eng 英文, cmn 中文
    suspend fun getTrending(view: Int, lan: String, limit: Int): List<Trending>? {
        return Client.get("/trending/feeds") {
            it.append("language", lan)
            it.append("limit", limit.toString())
            if (view > 0) it.append("view", view.toString())
        }.body<Response<List<Trending>>>().data
    }

    suspend fun found() {
//        return Client.post("$HOST/discover")
    }

    // https://api.folo.is/discover/rsshub?categories=popular&lang=zh-CN
    // categories: popular, hot, top, new, video, audio, image, notification
    suspend fun foundByCategory(category: String, lang: String): Map<String, RssHub>? {
        return Client.get("/discover/rsshub") {
            it.append("categories", category)
            it.append("lang", lang)
        }.body<Response<Map<String, RssHub>>>().data
    }

    // https://api.folo.is/discover/rsshub-analytics?lang=cmn
    suspend fun foundCategoryAnalytics(lang: String): Map<String, Analytics>? {
        return Client.get("/discover/rsshub-analytics") {
            it.append("lang", lang)
        }.body<Response<Map<String, Analytics>>>().data
    }

    // https://api.folo.is/entries
    suspend fun getEntries(view: Int, publishedAfter: String?, feedId: String?): List<Entries>? {
        val req = EntriesRequest(view, publishedAfter, if (feedId.isNullOrEmpty()) null else listOf(feedId))
        return Client.post("entries",
            req,typeInfo<EntriesRequest>()) {}
            .body<Response<List<Entries>>>().data
    }

    // https://api.folo.is/entries?id=194914549642612736
    suspend fun getEntryDetail(id: String): Entries? {
        return Client.get("entries") {
            it.append("id", id)
        }.body<Response<Entries>>().data
    }

    // https://api.folo.is/feeds?id=66526115085137920&url=rsshub%3A%2F%2Fhellogithub%2Fhome
    suspend fun getFeed(id: String, url: String): FeedDetail? {
        return Client.get("feeds") {
            it.append("id", id.toString())
            it.append("url", url)
        }.body<Response<FeedDetail>>().data
    }

    // https://api.folo.is/reads
    suspend fun read(req: ReadRequest): Boolean {
        return Client.post(
            "reads",
            req, typeInfo<ReadRequest>()
        ) {}
            .body<Response<Any?>>().code?.toInt() == 0
    }

    // https://api.folo.is/reads/all
    suspend fun readAll(req: ReadAllRequest): Boolean {
        return Client.post("reads/all",
            req, typeInfo<ReadAllRequest>()) {}
            .body<Response<Any?>>().code?.toInt() == 0
    }

    // https://api.folo.is/ai/summary?id=195008853191127040&language=zh-CN&target=content
    suspend fun getSummary(id: String, language: String = "en", target: String = "content"): String? {
        return Client.get("ai/summary") {
            it.append("id", id)
            it.append("language", language)
            it.append("target", target)
        }.body<Response<String>>().data
    }

    // https://api.folo.is/subscriptions
    suspend fun getSubscriptions(): List<Subscription>? {
        return Client.get("subscriptions") {}
            .body<Response<List<Subscription>>>().data
    }

    // https://api.folo.is/subscriptions
    suspend fun subscribe(req: SubscriptionRequest): Boolean {
        return Client.post("subscriptions",
            req, typeInfo<SubscriptionRequest>()) {}
            .body<Response<String?>>().code?.toInt() == 0
    }

    suspend fun unSubscribe(req: UnSubscriptRequest): Boolean {
        return Client.delete("subscriptions",
            req, typeInfo<UnSubscriptRequest>())
            .body<Response<String?>>().code?.toInt() == 0
    }

    // https://api.folo.is/entries/readability?id=198766949409064960
    suspend fun getReadability(id: String): Readability? {
        return Client.get("entries/readability") {
            it.append("id", id)
        }.body<Response<Readability>>().data
    }

    // https://api.folo.is/status/configs
    suspend fun config() {
        Client.get("/status/configs") {}
    }

    // https://api.folo.is/better-auth/get-session
    suspend fun getSession() {
        Client.get("better-auth/get-session") { }
    }

    suspend fun login(token: String, email: String, password: String, isSignIn: Boolean): Login {
        val api = if (isSignIn) "/better-auth/sign-in/email" else "/better-auth/sign-up/email"
        val req = SignUpRequest(email, email.substringBefore("@"), password)
        val r = Client.post(api, req, typeInfo<SignUpRequest>()) {
            append("x-token", "hc:${token}")
        }.body<Login>()
        return r
    }
}