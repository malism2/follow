package com.malism.follow

import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideIn
import androidx.compose.animation.slideOut
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.IntOffset
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.malism.follow.ui.LocalNavController
import com.malism.follow.ui.Router
import com.malism.follow.ui.account.SignInScreen
import com.malism.follow.ui.account.SignUpScreen
import com.malism.follow.ui.feed.FeedDetailScreen
import com.malism.follow.ui.feed.FeedListScreen
import com.malism.follow.ui.found.CategoryScreen
import com.malism.follow.ui.found.DiscoverScreen
import com.malism.follow.ui.found.FoundScreen
import com.malism.follow.ui.home.HomeScreen
import com.malism.follow.ui.me.FavoriteScreen
import com.malism.follow.ui.me.MeScreen
import com.malism.follow.ui.settings.AboutScreen
import com.malism.follow.ui.settings.SettingsScreen
import com.malism.follow.ui.feed.SubscriptionScreen

val mainScreens = listOf(
    Router.SPLASH,
    Router.HOME,
    Router.SUBSCRIPTION,
    Router.FOUND,
    Router.ME
)

fun bothInMainScreen(startRoute: String?, targetRoute: String?) =
    mainScreens.any { it == startRoute } && mainScreens.any { it == targetRoute }

private const val TRANSITION_DURATION = 200

@Composable
fun AppNavigation() {
    NavHost(
        navController = LocalNavController.current,
        startDestination = Router.HOME,
        route = Router.GRAPH,
        enterTransition = {
            if (bothInMainScreen(initialState.destination.route, targetState.destination.route)
            ) {
                fadeIn()
            } else {
                slideIn(animationSpec = tween(TRANSITION_DURATION, easing = FastOutLinearInEasing),
                    initialOffset = { IntOffset(it.width, 0) })
            }
        },
        exitTransition = {
            if (bothInMainScreen(initialState.destination.route, targetState.destination.route)) {
                fadeOut()
            } else {
                slideOut(animationSpec = tween(TRANSITION_DURATION, easing = FastOutLinearInEasing),
                    targetOffset = { IntOffset(-it.width, 0) })
            }
        },
        popEnterTransition = {
            if (bothInMainScreen(initialState.destination.route, targetState.destination.route)) {
                fadeIn()
            } else {
                slideIn(animationSpec = tween(TRANSITION_DURATION, easing = FastOutLinearInEasing),
                    initialOffset = { IntOffset(-it.width, 0) })
            }
        },
        popExitTransition = {
            if (bothInMainScreen(initialState.destination.route, targetState.destination.route)) {
                fadeOut()
            } else {
                slideOut(animationSpec = tween(durationMillis = TRANSITION_DURATION, easing = FastOutLinearInEasing),
                    targetOffset = { IntOffset(it.width, 0) })
            }
        }
    ) {
        composable(Router.HOME) {
            HomeScreen()
        }
        composable(Router.SUBSCRIPTION) {
            SubscriptionScreen()
        }
        composable(Router.FOUND) {
            FoundScreen()
        }
        composable(Router.ME) {
            MeScreen()
        }
        composable(Router.CATEGORY) {
            CategoryScreen()
        }
        composable<Router.Discover> {
            DiscoverScreen(it.toRoute())
        }
        composable<Router.FeedList> {
            FeedListScreen(it.toRoute())
        }
        composable<Router.FeedDetail> {
            FeedDetailScreen(it.toRoute())
        }
        composable(Router.SIGN_IN) {
            SignInScreen()
        }
        composable(Router.SIGN_UP) {
            SignUpScreen()
        }
        composable(Router.FAVORITE) {
            FavoriteScreen()
        }
        composable(Router.ME_ABOUT) {
            AboutScreen()
        }
        composable(Router.ME_SETTINGS) {
            SettingsScreen()
        }
    }
}