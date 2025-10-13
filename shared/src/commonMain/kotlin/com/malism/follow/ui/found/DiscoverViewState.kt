package com.malism.follow.ui.found

import com.malism.follow.http.response.Feed
import com.malism.follow.http.response.RssHub
import com.malism.widget.mvi.StateChange
import com.malism.widget.mvi.ViewState

sealed class HubSite {
    class HubHead(val name: String, val url: String, val icon: String, var category: String): HubSite()
    class SubSite(val name: String, val url: String, var count: Int): HubSite()
    class FeedSite(val feed: Feed): HubSite()
    class HubFoot(val maintainers: String): HubSite()
}

data class DiscoverViewState(
    val isLoading: Boolean = false,
    val data: List<HubSite>? = null
): ViewState

class DiscoverState(val data: Map<String, RssHub>? = null): StateChange
