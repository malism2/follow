package com.malism.follow.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FindInPage
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import com.malism.follow.shared.resources.Res
import com.malism.follow.shared.resources.sh_found
import com.malism.follow.shared.resources.sh_home
import com.malism.follow.shared.resources.sh_me
import com.malism.follow.shared.resources.sh_subscription
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

val LocalNavController = staticCompositionLocalOf<NavHostController> {
    error("No NavController provided")
}

class MainScreen(
    val tag: String,
    val route: String,
    val icon: ImageVector,
    val label: StringResource
) {
    companion object {
        val tabs = listOf(
            MainScreen("home", Router.HOME, Icons.Default.Home, Res.string.sh_home),
            MainScreen("follow", Router.SUBSCRIPTION, Icons.Default.Favorite, Res.string.sh_subscription),
            MainScreen("found", Router.FOUND, Icons.Default.FindInPage, Res.string.sh_found),
            MainScreen("me", Router.ME, Icons.Default.Person, Res.string.sh_me),
        )
    }
}

@Composable
fun BottomBar(currentRoute: String, nav: NavHostController = LocalNavController.current) {
    Box(modifier = Modifier.navigationBarsPadding()) {
        NavigationBar() {
            MainScreen.tabs.forEach { tab ->
                NavigationBarItem(
                    icon = { Icon(tab.icon, contentDescription = null) },
                    label = { Text(stringResource(tab.label)) },
                    selected = currentRoute == tab.route,
                    onClick = {
                        if (tab.route == Router.HOME) {
                            nav.popBackStack(route = tab.route, inclusive = false, saveState = true)
                        } else {
                            nav.navigate(tab.route) {
                                launchSingleTop = true
                                restoreState = true
                                popUpTo(Router.HOME) {
                                    saveState = true
                                }
                            }
                        }
                    }
                )
            }
        }
    }
}