package com.malism.widget.utils

actual fun logd(tag: String, msg: String, e: Throwable?) {
    android.util.Log.d(tag, msg, e)
}

actual fun loge(tag: String, msg: String, e: Throwable?) {
    android.util.Log.e(tag, msg, e)
}