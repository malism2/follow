package com.malism.follow.ui.found

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import com.malism.follow.http.response.Trending
import com.malism.follow.shared.resources.Res
import com.malism.follow.shared.resources.sh_found
import com.malism.follow.ui.BottomBar
import com.malism.follow.ui.LocalNavController
import com.malism.follow.ui.Router
import com.malism.widget.ui.Topbar
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun FoundScreen(nav: NavHostController = LocalNavController.current) {
    val vm: FoundViewModel = koinViewModel()
    val state = vm.viewState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = { Topbar(stringResource(Res.string.sh_found)) },
        bottomBar = { BottomBar(Router.FOUND) }
    ) {
        LazyColumn(modifier = Modifier.padding(it).fillMaxWidth()) {
            state.value.trending?.apply {
                itemsIndexed(this) { i, d ->
                    FoundItem(nav, i, d)
                }
            }
        }
    }
}

@Composable
fun FoundItem(nav: NavHostController, index: Int, item: Trending) {
    Row(
        modifier = Modifier.fillMaxWidth().height(64.dp).clickable {
            nav.navigate(Router.FeedList(item.view, item.feed.id, false))
        },
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            modifier = Modifier.padding(horizontal = 16.dp).size(32.dp),
            model = item.feed.image,
            contentDescription = ""
        )
        Column {
            Text(
                text = item.feed.title,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1
            )
            Text(
                text = item.feed.description ?: "",
                maxLines = 1
            )
        }
    }
}