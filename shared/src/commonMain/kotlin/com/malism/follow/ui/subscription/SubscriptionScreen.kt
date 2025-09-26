package com.malism.follow.ui.subscription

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import com.malism.follow.http.response.Subscription
import com.malism.follow.ui.BottomBar
import com.malism.follow.ui.LocalNavController
import com.malism.follow.ui.Router
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SubscriptionScreen(nav: NavHostController = LocalNavController.current) {
    val vm: SubscriptionViewModel = koinViewModel()
    val state = vm.viewState.collectAsStateWithLifecycle()
    Scaffold(bottomBar = {
        BottomBar(Router.SUBSCRIPTION)
    }) {
        LazyColumn(
            modifier = Modifier.padding(it).fillMaxWidth()
        ) {
            state.value.data.let { d ->
                if (d.isNullOrEmpty()) {

                } else {
                    items(d) { i ->
                        Subscription(nav, i)
                    }
                }
            }
        }
    }
}

@Composable
private fun Subscription(nav: NavHostController, d: Subscription) {
    Row(
        modifier = Modifier.height(64.dp).fillMaxWidth().clickable {

        },
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            modifier = Modifier.padding(16.dp).size(32.dp),
            model = d.feeds.image,
            contentDescription = ""
        )
        Column(modifier = Modifier.padding(end = 16.dp)) {
            Text(
                text = d.title ?: "",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}