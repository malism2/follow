package com.malism.follow.http

import com.malism.follow.http.response.Response
import com.malism.follow.http.response.RssHub
import com.malism.follow.http.response.Trending
import io.ktor.client.call.body
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

object DiscoverRepository {

    // https://api.folo.is/trending/feeds?language=eng&limit=20
    // view: null 全部, 0 文章，1 社交媒体， 2 图片， 3 视频， 4 音频， 5 通知
    // lan: eng 英文, cmn 中文
    fun getTrending(view: Int, lan: String = "eng", limit: Int = 20): Flow<List<Trending>?> = flow {
        val r = Client.get("/trending/feeds") {
            it.append("language", lan)
            it.append("limit", limit.toString())
            if (view > 0) it.append("view", view.toString())
        }.body<Response<List<Trending>>>().data
        emit(r)
    }.flowOn(Dispatchers.IO)

    suspend fun found() {
//        return Client.post("$HOST/discover")
    }

    // https://api.folo.is/discover/rsshub?categories=popular&lang=zh-CN
    // categories: popular, hot, top, new, video, audio, image, notification
    suspend fun foundByCategory(category: String, lang: String = "zh-CN"): Map<String, RssHub>? {
         return Client.get("/discover/rsshub") {
            it.append("categories", category)
            it.append("lang", lang)
        }.body<Response<Map<String, RssHub>>>().data
    }

}