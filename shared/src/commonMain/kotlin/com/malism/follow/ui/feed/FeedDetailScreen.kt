package com.malism.follow.ui.feed

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.malism.follow.ui.Router
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun FeedDetailScreen(feedDetail: Router.FeedDetail) {
    val vm: FeedDetailViewModel = koinViewModel(parameters = { parametersOf(feedDetail.id) })
    val state = vm.viewState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {}
    ) {
        Column(
            modifier = Modifier.padding(it).fillMaxWidth().padding(horizontal = 16.dp)
        ) {
            Text(
                text = state.value.data?.entries?.title ?: "",
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                modifier = Modifier.padding(top = 16.dp),
                text = state.value.data?.entries?.description ?: "",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                modifier = Modifier.padding(top = 16.dp),
                text = state.value.data?.entries?.content ?: "",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}