package com.malism.follow.ui.feed

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import coil3.compose.AsyncImage
import com.malism.follow.http.response.Entries
import com.malism.follow.shared.resources.Res
import com.malism.follow.shared.resources.sh_follow
import com.malism.follow.shared.resources.sh_unfollow
import com.malism.follow.ui.Empty
import com.malism.follow.ui.LocalNavController
import com.malism.follow.ui.Router
import com.malism.widget.mvi.EventListener
import com.malism.widget.mvi.FailEvent
import com.malism.widget.ui.Loading
import com.malism.widget.ui.PageLoading
import com.malism.widget.ui.Topbar
import com.malism.widget.ui.errorHolder
import com.malism.widget.ui.errorHolder2
import com.malism.widget.ui.placeHolder
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun FeedListScreen(f: Router.FeedList) {
    val nav = LocalNavController.current
    val navBackStackEntry = nav.getBackStackEntry(Router.GRAPH)
    val vm: FeedListViewModel = koinViewModel(viewModelStoreOwner = navBackStackEntry)
    val state = vm.viewState.collectAsStateWithLifecycle()
    val feeds = vm.pageFeed.collectAsLazyPagingItems()
    val loading by remember(state.value.isLoading, feeds.loadState.refresh) {
        derivedStateOf {
            state.value.isLoading || feeds.loadState.refresh is LoadState.Loading
        }
    }
//    val parentBackStackEntry = nav.previousBackStackEntry
//    val parentSavedStateHandle = parentBackStackEntry?.savedStateHandle

    LaunchedEffect(f.id) {
        vm.sendIntent(FeedListIntent(f))
    }

    Scaffold(
        topBar = {
            Topbar(f.title, true, nav) {
                OutlinedButton(
                    modifier = Modifier.height(24.dp).padding(end = 8.dp),
                    contentPadding = PaddingValues(horizontal = 6.dp, vertical = 2.dp),
                    onClick = {
                        vm.sendIntent(SubscribeIntent(f, !state.value.hasFollow))
//                        parentSavedStateHandle?.set("needRefresh", true)
                    }
                ) {
                    Text(
                        text = stringResource(if (state.value.hasFollow) Res.string.sh_unfollow else Res.string.sh_follow),
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }
        },
//        floatingActionButton = {
//            FloatingActionButton(onClick = {
//                scope.launch { vm.sendIntent(SubscribeIntent(!state.value.hasFollow)) }
//            }) {
//                Icon(
//                    imageVector = if (state.value.hasFollow) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
//                    contentDescription = ""
//                )
//            }
//        }
    ) {
        LazyColumn(modifier = Modifier.padding(it)) {
            if (feeds.itemCount == 0) {
                item { Empty() }
            } else {
                items(
                    count = feeds.itemCount
                ) { i ->
                    Entry(nav, feeds[i])
                }
            }
            item {
                PageLoading(feeds.loadState.append)
            }
        }
        Loading(loading) {  }
        EventListener(vm.singleEvent) { e ->
            when(e) {
                is FailEvent -> {
                //
                }
            }

        }
    }
}

@Composable
fun Entry(nav: NavHostController, d: Entries?) {
    if (d == null) return
    Card(
        colors = CardDefaults.cardColors(
            containerColor =
                if (d.read != true) MaterialTheme.colorScheme.surfaceContainerHighest
                else MaterialTheme.colorScheme.surfaceContainer
        ),
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        onClick = {
            d.entries?.id?.apply {
                nav.navigate(Router.FeedDetail(d.feeds?.title ?: "", this))
            }
        }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                modifier = Modifier.size(32.dp).clip(CircleShape),
                model = d.feeds?.icon,
                placeholder = placeHolder(),
                error = errorHolder(),
                contentDescription = null
            )
            Column(
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Text(
                    text = d.feeds?.title ?: "",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1
                )
                Text(
                    text = d.entries?.publishedAt ?: "",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1
                )
            }
        }
        Text(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp),
            text = d.entries?.title ?: "",
            style =
                if (d.read != true) MaterialTheme.typography.titleMedium
                else MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            overflow = TextOverflow.Ellipsis,
            maxLines = 2
        )
        Text(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 8.dp),
            text = d.entries?.description ?: "",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            overflow = TextOverflow.Ellipsis,
            maxLines = 4
        )
        d.entries?.media?.firstOrNull()?.url?.apply {
            AsyncImage(
                modifier = Modifier.fillMaxWidth().height(128.dp),
                contentScale = ContentScale.Crop,
                error = errorHolder2(),
                model = this,
                contentDescription = null
            )
        }
    }
}