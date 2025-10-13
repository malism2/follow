package com.malism.follow.ui.found

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.EventNote
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import com.malism.follow.http.response.Trending
import com.malism.follow.shared.resources.Res
import com.malism.follow.shared.resources.sh_found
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
fun FoundScreen(nav: NavHostController = LocalNavController.current) {
    val vm: FoundViewModel = koinViewModel()
    val state = vm.viewState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            Topbar(stringResource(Res.string.sh_found)){
                IconButton(
                    onClick = {
                        nav.navigate(Router.CATEGORY)
                    }
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Default.EventNote,
                        contentDescription = ""
                    )
                }
            }
        },
        bottomBar = { BottomBar(Router.FOUND) }
    ) {
        PullToRefreshBox(
            modifier = Modifier.padding(it).fillMaxSize(),
            state = rememberPullToRefreshState(),
            isRefreshing = state.value.isLoading,
            onRefresh = {
                vm.sendIntent(RefreshIntent())
            },
        ) {
            LazyColumn(modifier = Modifier.fillMaxWidth()) {
                state.value.trending.let { d ->
                    if (d.isNullOrEmpty()) {
                        item { Empty() }
                    } else {
                        itemsIndexed(d) { i, d ->
                            FoundItem(nav, i, d)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FoundItem(nav: NavHostController, index: Int, item: Trending) {
    Row(
        modifier = Modifier.fillMaxWidth().height(64.dp).clickable {
            nav.navigate(Router.FeedList(item.feed.title, item.view, item.feed.id,
                item.feed.url ?: "", item.feed.type))
        },
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            modifier = Modifier.padding(horizontal = 16.dp).size(32.dp).clip(CircleShape),
            model = item.feed.icon,
            placeholder = placeHolder(),
            error = errorHolder(),
            contentDescription = ""
        )
        Column {
            Text(
                text = item.feed.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1
            )
            if (!item.feed.description.isNullOrEmpty()) {
                Text(
                    text = item.feed.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
        }
    }
}