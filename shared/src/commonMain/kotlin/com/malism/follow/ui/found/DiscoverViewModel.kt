package com.malism.follow.ui.found

import com.malism.follow.http.Client
import com.malism.follow.http.Config
import com.malism.follow.http.DiscoverRepository
import com.malism.follow.http.response.RssHub
import com.malism.widget.mvi.BaseViewModel
import com.malism.widget.mvi.FailState
import com.malism.widget.mvi.InitIntent
import com.malism.widget.mvi.Intent
import com.malism.widget.mvi.LoadingState
import com.malism.widget.mvi.RefreshIntent
import com.malism.widget.mvi.StateChange
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart

class DiscoverViewModel(
    private val category: String
): BaseViewModel<DiscoverViewState>(DiscoverViewState()) {

    override fun processIntent(intent: Flow<Intent>): Flow<StateChange> {
        return merge(
            intent.filter { it is InitIntent || it is RefreshIntent }.flatMapConcat { _ ->
                DiscoverRepository.foundByCategory(category).map { d ->
                    DiscoverState(d) as StateChange
                }.onStart {
                    emit(LoadingState())
                }.catch {
                    emit(FailState(it))
                }
            }
        )
    }

    override fun reduce(
        change: StateChange,
        old: DiscoverViewState
    ): DiscoverViewState {
        return when(change) {
            is DiscoverState -> {
                old.copy(isLoading = false, data = toHubSite(change.data))
            }
            is LoadingState -> {
                old.copy(isLoading = true)
            }
            else -> {
                old.copy(isLoading = false)
            }
        }
    }

    private fun toHubSite(data: Map<String, RssHub>?): List<HubSite> {
        val an = DiscoverRepository.analytics
        val l = mutableListOf<HubSite>()
        var h: HubSite.HubHead?
        var s: HubSite.SubSite?
        val m = mutableListOf<String>()
        data?.forEach { (k,v) ->
            h = HubSite.HubHead(v.name, v.url ?: "", Client.discoverIcon(v.url), "")
            l.add(h)
            m.clear()
            v.routes?.forEach { (sk, sv) ->
                if (h.category.isEmpty()) h.category = sv.categories?.firstOrNull() ?: ""
                if (m.size < 7) {
                    m.addAll(sv.maintainers ?: emptyList())
                }
                s = HubSite.SubSite(sv.name, "rsshub://$k${sk}", 0)
                l.add(s)
                an?.get("/${k}$sk")?.let { a ->
                    s.count = a.subscriptionCount ?: 0
                    a.topFeeds?.forEach { f ->
                        l.add(HubSite.FeedSite(f))
                    }
                }
            }
            l.add(HubSite.HubFoot(m.joinToString(prefix = "@", separator = ", @")))
        }
        return l
    }
}