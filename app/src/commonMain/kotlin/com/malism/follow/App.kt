package com.malism.follow

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.navigation.compose.rememberNavController
import com.malism.follow.ui.LocalNavController
import com.malism.follow.ui.account.AccountViewModel
import com.malism.follow.ui.found.FoundViewModel
import com.malism.follow.ui.home.HomeViewModel
import com.malism.follow.ui.me.MeViewModel
import com.malism.follow.ui.subscription.SubscriptionViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinApplication
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val module = module {
    single {  }
}

@Composable
@Preview
fun App() {
    KoinApplication(application = {
        modules(module, modelS)
    }) {
        MaterialTheme {
            val navController = rememberNavController()
            CompositionLocalProvider(LocalNavController provides navController) {
                AppNavigation()
            }
        }
    }
}