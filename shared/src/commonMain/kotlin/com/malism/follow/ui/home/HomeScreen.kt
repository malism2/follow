package com.malism.follow.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import com.malism.follow.http.response.Entries
import com.malism.follow.ui.BottomBar
import com.malism.follow.ui.LocalNavController
import com.malism.follow.ui.Router
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HomeScreen(nav: NavHostController = LocalNavController.current) {
    val vm: HomeViewModel = koinViewModel()
    val state = vm.viewState.collectAsStateWithLifecycle()

    Scaffold(bottomBar = {
        BottomBar(Router.HOME)
    }) {
        LazyColumn(
            modifier = Modifier.padding(it).fillMaxWidth()
        ) {
            state.value.data.let { d ->
                if (d.isNullOrEmpty()) {

                } else {
                    items(d) { i ->
                        Entry(nav, i)
                    }
                }
            }
        }
    }
}

@Composable
private fun Entry(nav: NavHostController, d: Entries) {
    Row(
        modifier = Modifier.fillMaxWidth().height(64.dp).clickable {

        },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Text(
                text = d.feeds?.title ?: "",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}