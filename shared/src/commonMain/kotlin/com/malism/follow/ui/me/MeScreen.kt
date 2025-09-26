package com.malism.follow.ui.me

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import com.malism.follow.shared.resources.Res
import com.malism.follow.shared.resources.sh_found
import com.malism.follow.shared.resources.sh_ic_avatar
import com.malism.follow.shared.resources.sh_sign_in
import com.malism.follow.ui.BottomBar
import com.malism.follow.ui.LocalNavController
import com.malism.follow.ui.Router
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MeScreen() {
    val nav = LocalNavController.current
    val vm: MeViewModel = koinViewModel()
    val state = vm.viewState.collectAsStateWithLifecycle()

    Scaffold(bottomBar = {
        BottomBar(Router.ME)
    }) {
        Column(modifier = Modifier.padding(it).fillMaxWidth()) {
            UserInfo(state.value, nav)
        }
    }
}

@Composable
private fun UserInfo(state: MeViewState, nav: NavHostController) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            modifier = Modifier.padding(end = 16.dp)
                .size(64.dp).clip(RoundedCornerShape(32.dp)),
            model = state.avatar,
//            placeholder = painterResource(Res.drawable.sh_ic_avatar),
            contentDescription = "avatar"
        )
        if (state.hasLogin) {
            Text(
                text = state.name ?: "",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.clickable {

                }
            )
        } else {
            Text(
                text = stringResource(Res.string.sh_sign_in),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.clickable {
                    nav.navigate(Router.SIGN_IN)
                }
            )
        }
    }
}