package com.malism.follow.ui.account

import androidx.compose.runtime.Composable

@Composable()
expect fun HCaptchaScreen(onResult: (Int, String) -> Unit)
