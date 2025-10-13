package com.malism.follow.http

import com.malism.follow.http.response.Analytics
import com.malism.follow.http.response.RssHub
import com.malism.follow.http.response.Trending
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

object DiscoverRepository {

    var analytics: Map<String, Analytics>? = null
        private set

    // view: null 全部, 0 文章，1 社交媒体， 2 图片， 3 视频， 4 音频， 5 通知
    // lan: eng 英文, cmn 中文
    fun getTrending(view: Int, lan: String = "eng", limit: Int = 20): Flow<List<Trending>?> = flow {
        val r = API.getTrending(view, lan, limit)
        emit(r)
    }.flowOn(Dispatchers.IO)

    // categories: popular, hot, top, new, video, audio, image, notification
    fun foundByCategory(category: String, lang: String = "zh-CN"): Flow<Map<String, RssHub>?> = flow {
        getAnalytics()
        val r = API.foundByCategory(category, lang)
        emit(r)
    }.flowOn(Dispatchers.IO)

    private suspend fun getAnalytics(lang: String = "cmn") {
        if (analytics == null) analytics = API.foundCategoryAnalytics(lang)
    }
}