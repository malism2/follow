package com.malism.follow.http

import com.malism.follow.http.request.EntriesRequest
import com.malism.follow.http.request.ReadAllRequest
import com.malism.follow.http.request.ReadRequest
import com.malism.follow.http.request.SubscriptionRequest
import com.malism.follow.http.request.UnSubscriptRequest
import com.malism.follow.http.response.Entries
import com.malism.follow.http.response.FeedDetail
import com.malism.follow.http.response.Response
import com.malism.follow.http.response.Subscription
import io.ktor.client.call.body
import io.ktor.util.reflect.typeInfo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

object FeedRepository {

    // https://api.folo.is/entries
    suspend fun getEntries(view: Int, vararg feedId: String): Flow<List<Entries>?> = flow {
        val r = Client.post("entries",
            EntriesRequest(view, feedId.toList()), typeInfo<EntriesRequest>()) {}
            .body<Response<List<Entries>>>().data
        emit(r)
    }.flowOn(Dispatchers.IO)

    // https://api.folo.is/entries?id=194914549642612736
    suspend fun getEntry(id: String): Flow<Entries?> = flow {
        val r = Client.get("entries") {
            it.append("id", id)
        }.body<Response<Entries>>().data
        emit(r)
    }.flowOn(Dispatchers.IO)

    // https://api.folo.is/feeds?id=66526115085137920&url=rsshub%3A%2F%2Fhellogithub%2Fhome
    suspend fun getFeed(id: Long, url: String): Flow<FeedDetail?> = flow {
        val r = Client.get("feeds") {
            it.append("id", id.toString())
            it.append("url", url)
        }.body<Response<FeedDetail>>().data
        emit(r)
    }.flowOn(Dispatchers.IO)

    // https://api.folo.is/reads
    suspend fun read(vararg feedIds: String): Flow<Boolean> = flow {
        val r = Client.post("reads",
            ReadRequest(feedIds.toList()), typeInfo<ReadRequest>()) {}
            .body<Response<Any?>>().code?.toInt() == 0
        emit(r)
    }.flowOn(Dispatchers.IO)

    // https://api.folo.is/reads/all
    suspend fun readAll(feedIdList: List<String>): Flow<Boolean> = flow {
        val r = Client.post("reads/all",
            ReadAllRequest(feedIdList), typeInfo<ReadAllRequest>()) {}
            .body<Response<Any?>>().code?.toInt() == 0
        emit(r)
    }.flowOn(Dispatchers.IO)

    // https://api.folo.is/ai/summary?id=195008853191127040&language=zh-CN&target=content
    suspend fun getSummary(id: String, language: String, target: String): Flow<String?> = flow {
        val r = Client.get("ai/summary") {
            it.append("id", id)
            it.append("language", language)
            it.append("target", target)
        }.body<Response<String>>().data
        emit(r)
    }.flowOn(Dispatchers.IO)

    // https://api.folo.is/subscriptions
    suspend fun getSubscriptions(): Flow<List<Subscription>?> = flow {
        val r =  Client.get("subscriptions") {}
            .body<Response<List<Subscription>>>().data
        emit(r)
    }.flowOn(Dispatchers.IO)

    // https://api.folo.is/subscriptions
    suspend fun subscript(feedId: String, type: String, url: String, userId: String,
                              view: Int, isPrivate: Boolean
    ): Flow<Boolean> = flow {
        val req = SubscriptionRequest(feedId, isPrivate, type, url, userId, view)
        val r = Client.post("subscriptions", req, typeInfo<SubscriptionRequest>()) {}
            .body<Response<Any?>>().code?.toInt() == 0
        emit(r)
    }.flowOn(Dispatchers.IO)

    suspend fun unSubscript(feedIdList: List<String>): Flow<Boolean> = flow {
        val r = Client.delete("subscriptions",
            UnSubscriptRequest(feedIdList), typeInfo<UnSubscriptRequest>())
            .body<Response<Any?>>().code?.toInt() == 0
        emit(r)
    }.flowOn(Dispatchers.IO)
}