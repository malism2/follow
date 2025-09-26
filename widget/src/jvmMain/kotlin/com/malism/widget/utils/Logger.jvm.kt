package com.malism.widget.utils

private val log = java.util.logging.Logger.getLogger("Logger")

actual fun logd(tag: String, msg: String, e: Throwable?) {
    log.info("[$tag] $msg ${e?.message}")
}

actual fun loge(tag: String, msg: String, e: Throwable?) {
    log.warning("[$tag] $msg ${e?.message}")
}