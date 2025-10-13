package com.malism.follow.http

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.malism.follow.http.response.Entries
import com.malism.widget.utils.Logger

class EntriesPageSource(
    private val view: Int,
    private val feedId: String? = null
): PagingSource<String, Entries>() {

    override fun getRefreshKey(state: PagingState<String, Entries>): String? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey
        }
    }

    override suspend fun load(params: LoadParams<String>): LoadResult<String, Entries> {
        val k = params.key
        try {
            val d = API.getEntries(view, k, feedId)
            Logger.d("load feed ${k}, next key ${d?.lastOrNull()?.entries?.publishedAt}")
            return LoadResult.Page(
                data = d ?: emptyList(),
                prevKey = null,
                nextKey = d?.lastOrNull()?.entries?.publishedAt
            )
        } catch (e: Throwable) {
            return LoadResult.Error(e)
        }
    }
}