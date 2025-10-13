package com.malism.follow.ui.feed

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import com.malism.follow.http.response.Subscription
import com.malism.follow.shared.resources.Res
import com.malism.follow.shared.resources.sh_subscription
import com.malism.follow.ui.BottomBar
import com.malism.follow.ui.Empty
import com.malism.follow.ui.LocalNavController
import com.malism.follow.ui.Router
import com.malism.widget.mvi.RefreshIntent
import com.malism.widget.ui.Topbar
import com.malism.widget.ui.errorHolder
import com.malism.widget.ui.placeHolder
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SubscriptionScreen(nav: NavHostController = LocalNavController.current) {
    val navBackStackEntry = nav.getBackStackEntry(Router.GRAPH)
    val vm: FeedListViewModel = koinViewModel(viewModelStoreOwner = navBackStackEntry)
    val state = vm.viewState.collectAsStateWithLifecycle()
    val scop = rememberCoroutineScope()
//    val parentBackStackEntry = nav.currentBackStackEntryAsState().value
//    val parentSavedStateHandle = parentBackStackEntry?.savedStateHandle
//
//    LaunchedEffect(parentSavedStateHandle) {
//        parentSavedStateHandle?.getStateFlow("needRefresh", false)?.collect {
//            if (it) {
//                vm.sendIntent(RefreshIntent())
//                parentSavedStateHandle["needRefresh"] = false
//            }
//        }
//    }

    Scaffold(
        topBar = { Topbar(stringResource(Res.string.sh_subscription)) },
        bottomBar = {
            BottomBar(Router.SUBSCRIPTION) }
    ) {
        PullToRefreshBox(
            modifier = Modifier.padding(it).fillMaxSize(),
            state = rememberPullToRefreshState(),
            isRefreshing = state.value.isSubLoading,
            onRefresh = {
                vm.sendIntent(RefreshIntent())
            },
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxWidth()
            ) {
                state.value.subs.let { d ->
                    if (d.isNullOrEmpty()) {
                        item { Empty() }
                    } else {
                        items(d) { i ->
                            Subscription(nav, i)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun Subscription(nav: NavHostController, d: Subscription) {
    Card(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        onClick = {
            nav.navigate(Router.FeedList(d.feeds.title, d.view, d.feeds.id,
                d.feeds.url ?: "", d.feeds.type))
        }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                modifier = Modifier.size(32.dp).clip(CircleShape),
                model = d.feeds.icon,
                placeholder = placeHolder(),
                error = errorHolder(),
                contentDescription = ""
            )
            Column(
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Text(
                    text = d.feeds.title,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1
                )
                Text(
                    text = d.createdAt ?: "",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1
                )
            }
        }

        if (!d.title.isNullOrEmpty()) {
            Text(
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp),
                text = d.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
        Text(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 16.dp),
            text = d.feeds.description ?: "",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}