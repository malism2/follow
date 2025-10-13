package com.malism.follow.http

import androidx.paging.Pager
import androidx.paging.PagingConfig
import com.malism.follow.http.request.ReadAllRequest
import com.malism.follow.http.request.ReadRequest
import com.malism.follow.http.request.SubscriptionRequest
import com.malism.follow.http.request.UnSubscriptRequest
import com.malism.follow.http.response.Entries
import com.malism.follow.http.response.FeedDetail
import com.malism.follow.http.response.Readability
import com.malism.follow.http.response.Subscription
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

object FeedRepository {

    fun getEntriesPage(view: Int, feedId: String? = null) = Pager(
        config = PagingConfig(
            pageSize = 10,
            enablePlaceholders = false,
            initialLoadSize = 10,
            prefetchDistance = 2,
        ),
        pagingSourceFactory = { EntriesPageSource(view, feedId) }
    ).flow.flowOn(Dispatchers.IO)

    fun getEntryDetail(id: String): Flow<Pair<Entries?, String?>> = flow {
        val r = API.getEntryDetail(id)
        val s = try {
            API.getSummary(id)
        } catch (e: Throwable) {
            null
        }
        emit(Pair(r, s))
    }.flowOn(Dispatchers.IO)

    fun getFeed(id: String, url: String): Flow<FeedDetail?> = flow {
        val r = API.getFeed(id, url)
        emit(r)
    }.flowOn(Dispatchers.IO)

    fun read(vararg feedIds: String): Flow<Boolean> = flow {
        val r = API.read(ReadRequest(feedIds.toList()))
        emit(r)
    }.flowOn(Dispatchers.IO)

    fun readAll(feedIdList: List<String>): Flow<Boolean> = flow {
        val r = API.readAll(ReadAllRequest(feedIdList))
        emit(r)
    }.flowOn(Dispatchers.IO)

    fun getSubscriptions(): Flow<List<Subscription>?> = flow {
        val r = API.getSubscriptions()
        emit(r)
    }.flowOn(Dispatchers.IO)

    fun subscribe(feedId: String, type: String, url: String, view: Int,
                          isPrivate: Boolean): Flow<Boolean> = flow {
        val userId = UserRepository.userInfo()?.id ?: ""
        val req = SubscriptionRequest(feedId, isPrivate, type, url, userId, view)
        val r = API.subscribe(req)
        emit(r)
    }.flowOn(Dispatchers.IO)

    suspend fun unSubscribe(feedIdList: List<String>): Flow<Boolean> = flow {
        val r = API.unSubscribe(UnSubscriptRequest(feedIdList))
        emit(r)
    }.flowOn(Dispatchers.IO)

    // https://api.folo.is/entries/readability?id=198766949409064960
    suspend fun getReadability(id: String): Flow<Readability?> = flow {
        val r = API.getReadability(id)
        emit(r)
    }.flowOn(Dispatchers.IO)
}