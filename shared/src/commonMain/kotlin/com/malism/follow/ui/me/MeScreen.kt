package com.malism.follow.ui.me

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import com.malism.follow.shared.resources.Res
import com.malism.follow.shared.resources.sh_favorite
import com.malism.follow.shared.resources.sh_ic_avatar
import com.malism.follow.shared.resources.sh_me
import com.malism.follow.shared.resources.sh_me_about
import com.malism.follow.shared.resources.sh_me_settings
import com.malism.follow.shared.resources.sh_sign_in
import com.malism.follow.ui.BottomBar
import com.malism.follow.ui.LocalNavController
import com.malism.follow.ui.Router
import com.malism.widget.ui.Topbar
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MeScreen() {
    val nav = LocalNavController.current
    val vm: MeViewModel = koinViewModel()
    val state = vm.viewState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = { Topbar(stringResource(Res.string.sh_me)) },
        bottomBar = {
            BottomBar(Router.ME)
        }
    ) {
        Column(modifier = Modifier.padding(it).fillMaxWidth()) {
            UserInfo(state.value, nav)
            Spacer(modifier = Modifier.height(24.dp))
            Item(Icons.Filled.Favorite, stringResource(Res.string.sh_favorite)) {
                nav.navigate(Router.FAVORITE)
            }
            Item(Icons.Filled.Settings, stringResource(Res.string.sh_me_settings)) {
                nav.navigate(Router.ME_SETTINGS)
            }
            Item(Icons.Filled.Info, stringResource(Res.string.sh_me_about)) {
                nav.navigate(Router.ME_ABOUT)
            }
        }
    }
}

@Composable
private fun UserInfo(state: MeViewState, nav: NavHostController) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AsyncImage(
            modifier = Modifier.padding(end = 16.dp).size(64.dp).clip(CircleShape),
            model = state.avatar,
            placeholder = painterResource(Res.drawable.sh_ic_avatar),
            error = painterResource(Res.drawable.sh_ic_avatar),
            contentDescription = "avatar"
        )
        if (state.hasLogin) {
            Text(
                text = state.name ?: "",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 8.dp)
            )
        } else {
            OutlinedButton(
                modifier = Modifier.widthIn(min = 128.dp).padding(top = 8.dp).height(44.dp),
                onClick = { nav.navigate(Router.SIGN_IN) }
            ) {
                Text(
                    text = stringResource(Res.string.sh_sign_in),
                )
            }
        }
    }
}

@Composable
private fun Item(icon: ImageVector, text: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(start = 8.dp).weight(1.0f)
            )
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}