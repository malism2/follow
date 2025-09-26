package com.malism.follow.ui.account

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.hcaptcha.sdk.HCaptchaCompose
import com.hcaptcha.sdk.HCaptchaConfig
import com.hcaptcha.sdk.HCaptchaEvent
import com.hcaptcha.sdk.HCaptchaResponse
import com.hcaptcha.sdk.HCaptchaSize
import com.hcaptcha.sdk.HCaptchaTheme
import com.malism.widget.utils.Logger

@Composable
actual fun HCaptchaScreen(onResult: (Int, String) -> Unit) {
    val hCaptcha = remember {
        HCaptchaConfig.builder()
            .siteKey("f5324fa4-91a0-4c72-840e-001220a6ebda")
            .size(HCaptchaSize.NORMAL)
            .theme(HCaptchaTheme.LIGHT)
            .build()
    }
    HCaptchaCompose(hCaptcha) {
        when(it) {
            is HCaptchaResponse.Success -> {
                Logger.d("hCaptcha success: ${it.token}")
                onResult(0, it.token)
            }
            is HCaptchaResponse.Failure -> {
                onResult(1, "")
                Logger.d("hCaptcha failed: ${it.error.message}")
            }
            is HCaptchaResponse.Event -> {
                Logger.d("hCaptcha event: $it")
                if (it.event == HCaptchaEvent.Loaded) {
                    onResult(2, "")
                }
            }
        }
    }
}