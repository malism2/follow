package com.malism.follow.ui.home

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.malism.follow.shared.resources.Res
import com.malism.follow.shared.resources.sh_home
import com.malism.follow.ui.BottomBar
import com.malism.follow.ui.Empty
import com.malism.follow.ui.LocalNavController
import com.malism.follow.ui.Router
import com.malism.follow.ui.feed.Entry
import com.malism.widget.ui.PageLoading
import com.malism.widget.ui.Topbar
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalMaterial3Api::class, ExperimentalTime::class)
@Composable
fun HomeScreen(nav: NavHostController = LocalNavController.current) {
    val vm: HomeViewModel = koinViewModel()
//    val state = vm.viewState.collectAsStateWithLifecycle()
    val data = vm.pageEntries.collectAsLazyPagingItems()
//    val scop = rememberCoroutineScope()

    Scaffold(
        topBar = { Topbar(stringResource(Res.string.sh_home)) },
        bottomBar = {
            BottomBar(Router.HOME) }
    ) {
        PullToRefreshBox(
            modifier = Modifier.padding(it).fillMaxSize(),
            state = rememberPullToRefreshState(),
            isRefreshing = data.loadState.refresh is LoadState.Loading,
            onRefresh = {
                data.refresh()
            },
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                if (data.itemCount == 0) {
                    item { Empty() }
                } else {
                    items(
                        count = data.itemCount,
                    ) { i ->
                        Entry(nav, data[i])
                    }
                }
                item {
                    PageLoading(data.loadState.append)
                }
            }
        }
    }
}



