package com.malism.follow.ui.found

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import com.malism.follow.ui.Empty
import com.malism.follow.ui.LocalNavController
import com.malism.follow.ui.Router
import com.malism.widget.mvi.RefreshIntent
import com.malism.widget.ui.Topbar
import com.malism.widget.ui.errorHolder
import com.malism.widget.ui.placeHolder
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun DiscoverScreen(category: Router.Discover) {
    val nav = LocalNavController.current
    val vm: DiscoverViewModel = koinViewModel(parameters = { parametersOf(category.id) })
    val state = vm.viewState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            Topbar(title = category.category, true, nav)
        }
    ) {
        PullToRefreshBox(
            modifier = Modifier.padding(it).fillMaxSize(),
            state = rememberPullToRefreshState(),
            isRefreshing = state.value.isLoading,
            onRefresh = {
                vm.sendIntent(RefreshIntent())
            },
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxWidth()
            ) {
                state.value.data.let { d ->
                    if (d.isNullOrEmpty()) {
                        item { Empty()}
                    } else {
                        items(d) { i ->
                            when (i) {
                                is HubSite.HubHead -> Head(i)
                                is HubSite.SubSite -> Site(i)
                                is HubSite.FeedSite -> Sub(nav, i)
                                is HubSite.HubFoot -> Foot(i)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun Head(data: HubSite.HubHead) {
    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 8.dp)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline,
                shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = data.icon,
            contentDescription = null,
            placeholder = placeHolder(),
            error = errorHolder(),
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .size(24.dp)
                .clip(CircleShape)
        )
        Text(
            text = data.name,
            style = MaterialTheme.typography.titleSmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = data.category,
            style = MaterialTheme.typography.bodySmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(end = 16.dp)
        )
    }
}

@Composable
private fun Site(data: HubSite.SubSite) {
    Row(
        modifier = Modifier.fillMaxWidth().height(48.dp)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        VerticalDivider(
            modifier = Modifier.fillMaxHeight(),
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.outline,
        )
        Text(
            modifier = Modifier.padding(start = 8.dp),
            text = "\uD83D\uDD38",
//            color = MaterialTheme.colorScheme.primary
        )
        Text(
            modifier = Modifier.padding(start = 4.dp),
            text = data.name,
            style = MaterialTheme.typography.titleSmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            modifier = Modifier.padding(horizontal = 8.dp).weight(1f),
            text = data.url,
            style = MaterialTheme.typography.bodySmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            modifier = Modifier.padding(end = 16.dp),
            text = data.count.toString(),
            style = MaterialTheme.typography.bodySmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        VerticalDivider(
            modifier = Modifier.fillMaxHeight(),
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.outline,
        )
    }
}

@Composable
private fun Sub(nav: NavHostController, data: HubSite.FeedSite) {
    Row(
        modifier = Modifier.fillMaxWidth().height(36.dp)
            .clickable {
                nav.navigate(Router.FeedList(data.feed.title, 0, data.feed.id, data.feed.url ?: "", data.feed.type))
            }
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        VerticalDivider(
            modifier = Modifier.fillMaxHeight(),
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.outline,
        )
        AsyncImage(
            model = data.feed.icon,
            contentDescription = null,
            placeholder = placeHolder(),
            error = errorHolder(),
            modifier = Modifier
                .padding(start = 32.dp, end = 8.dp)
                .size(24.dp)
                .clip(CircleShape)
        )
        Text(
            text = data.feed.title,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        VerticalDivider(
            modifier = Modifier.fillMaxHeight(),
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.outline,
        )
    }
}

@Composable
private fun Foot(data: HubSite.HubFoot) {
    Box(
        modifier = Modifier.fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, bottom = 8.dp)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline,
                shape = RoundedCornerShape(bottomStart = 8.dp, bottomEnd = 8.dp)
            )
    ) {
        Text(
            text = data.maintainers,
            style = MaterialTheme.typography.bodySmall,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        )
    }
}
