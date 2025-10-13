package com.malism.follow

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.navigation.compose.rememberNavController
import com.malism.follow.theme.AppTheme
import com.malism.follow.ui.LocalNavController
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinApplication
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
        AppTheme {
            val navController = rememberNavController()
            CompositionLocalProvider(LocalNavController provides navController) {
                AppNavigation()
            }
        }
    }
}