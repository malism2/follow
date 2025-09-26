package com.malism.widget.utils


object Logger {
    private const val TAG = "follow"
    private var isDebug = true

    fun initial(isDebug: Boolean) {
        this.isDebug = isDebug
    }

    fun d(tag: String, msg: String, e: Throwable? = null) {
        if (isDebug) {
            logd(tag, msg, e)
        }
    }

    fun d(msg: String, e: Throwable? = null) {
        d(TAG, msg, e)
    }

    fun e(tag: String, msg: String, e: Throwable? = null) {
        loge(tag, msg, e)
    }

    fun e(msg: String, e: Throwable? = null) {
        e(TAG, msg, e)
    }
}

expect fun logd(tag: String, msg: String, e: Throwable? = null)
expect fun loge(tag: String, msg: String, e: Throwable? = null)
