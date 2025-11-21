package com.malism.follow.ui.feed

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReadMore
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import be.digitalia.compose.htmlconverter.htmlToAnnotatedString
import chaintech.videoplayer.host.MediaPlayerHost
import chaintech.videoplayer.model.AudioFile
import chaintech.videoplayer.model.AudioPlayerConfig
import chaintech.videoplayer.ui.audio.AudioPlayerComposable
import chaintech.videoplayer.ui.video.VideoPlayerComposable
import com.malism.follow.http.response.Attachment
import com.malism.follow.shared.resources.Res
import com.malism.follow.shared.resources.feed_detail_summary
import com.malism.follow.ui.LocalNavController
import com.malism.follow.ui.Router
import com.malism.widget.ui.Loading
import com.malism.widget.ui.Topbar
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun FeedDetailScreen(feedDetail: Router.FeedDetail) {
    val nav: NavHostController = LocalNavController.current
    val vm: FeedDetailViewModel = koinViewModel(parameters = { parametersOf(feedDetail.id) })
    val state = vm.viewState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            Topbar(title = feedDetail.title, true, nav) {
                IconButton(
                    onClick = {
                        if (state.value.readText.isNullOrEmpty()) {
                            vm.sendIntent(ReadMoreIntent())
                        }
                    }
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Default.ReadMore,
                        contentDescription = null
                    )
                }
            }
        }
    ) {
        Loading(state.value.isLoading)
        Column(
            modifier = Modifier.padding(it).fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = state.value.data?.entries?.title ?: "",
                style = MaterialTheme.typography.titleLarge
            )
            if (state.value.data?.entries?.publishedAt != null) {
                Row(
                    modifier = Modifier.padding(top = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        modifier = Modifier.size(12.dp),
                        imageVector = Icons.Outlined.CalendarMonth,
                        contentDescription = null
                    )
                    Text(
                        modifier = Modifier.padding(start = 2.dp),
                        text = state.value.data?.entries?.publishedAt ?: "",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
            Media(state.value.mineType, state.value.data?.entries?.attachments)
            Summary(state.value.summary)
            ReadText(state.value.readText)
        }
    }
}

@Composable
private fun Summary(summary: String?) {
    if (summary.isNullOrEmpty()) return
    Column(
        modifier = Modifier
            .padding(top = 16.dp)
            .background(
                color = MaterialTheme.colorScheme.surfaceContainer,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(Res.string.feed_detail_summary),
            style = MaterialTheme.typography.titleSmall
        )
        Text(
            text = summary,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
private fun ReadText(readText: String?) {
    if (readText.isNullOrEmpty()) return
    val text = remember(readText) { htmlToAnnotatedString(readText) }
    Text(
        modifier = Modifier.padding(vertical = 16.dp),
        text = text,
        style = MaterialTheme.typography.bodyMedium
    )
}

@Composable
private fun Media(type: Int?, att: List<Attachment>?) {
    if (att.isNullOrEmpty() || type == null) return
    val audios = remember { att.map { AudioFile(it.url, "") } }
    val playerHost = remember { MediaPlayerHost(mediaUrl = att.firstOrNull()?.url ?: "", isPaused = true, isLooping = false) }
    Card(
        modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
    ) {
        if (type == 3) {
            VideoPlayerComposable(
                modifier = Modifier.fillMaxWidth(),
                playerHost = playerHost
            )
        } else if (type == 2) {
            AudioPlayerComposable(
                modifier = Modifier.fillMaxWidth(),
                audios = audios,
                playerHost = playerHost,
                audioPlayerConfig = AudioPlayerConfig(
                    backgroundColor = MaterialTheme.colorScheme.surfaceContainer,
                    fontColor = MaterialTheme.colorScheme.onSurface,
                    iconsTintColor = MaterialTheme.colorScheme.onSurface,
//                seekBarThumbColor = MaterialTheme.colorScheme.primary,
//                seekBarActiveTrackColor = MaterialTheme.colorScheme.primary,
                    seekBarInactiveTrackColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    controlsBottomPadding = 16.dp
                )
            )
        }
    }
}