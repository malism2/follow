package com.malism.widget.utils

import platform.Foundation.NSLog

actual fun logd(tag: String, msg: String, e: Throwable?) {
    if (e != null) {
        NSLog("ERROR: [$tag] $msg. Throwable: $e CAUSE ${e.cause}")
    } else {
        NSLog("ERROR: [$tag] $msg")
    }
}

actual fun loge(tag: String, msg: String, e: Throwable?) {
    if (e != null) {
        NSLog("DEBUG: [$tag] $msg. Throwable: $e CAUSE ${e.cause}")
    } else {
        NSLog("DEBUG: [$tag] $msg")
    }
}