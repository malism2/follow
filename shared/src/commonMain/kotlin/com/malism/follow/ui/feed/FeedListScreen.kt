package com.malism.follow.ui.feed

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import com.malism.follow.http.response.Entries
import com.malism.follow.ui.LocalNavController
import com.malism.follow.ui.Router
import com.malism.widget.ui.Loading
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun FeedListScreen(f: Router.FeedList) {
    val nav = LocalNavController.current
    val vm: FeedListViewModel =
        koinViewModel(parameters = { parametersOf(f.view, f.id, f.follow) })
    val state = vm.viewState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {},
        floatingActionButton = {

        }
    ) {
        LazyColumn {
            state.value.data.let { d ->
                if (d.isNullOrEmpty()) {

                } else {
                    items(d) { i ->
                        Feed(nav, i)
                    }
                }
            }
        }
        if (state.value.isLoading) {
            Loading {  }
        }
    }
}

@Composable
private fun Feed(nav: NavHostController, d: Entries) {
    Row(
        modifier = Modifier.fillMaxWidth().height(64.dp).clickable {
            d.entries?.id?.apply {
                nav.navigate(Router.FeedDetail(this))
            }
        }
    ) {
        AsyncImage(
            modifier = Modifier.padding(horizontal = 16.dp).size(48.dp),
            model = d.entries?.media?.getOrNull(0)?.url,
            contentDescription = ""
        )
        Column {
            Text(
                text = d.entries?.title ?: "",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}