package com.malism.widget.utils

import io.github.aakira.napier.Napier

object Logger {
    private const val TAG = "follow"
    private var isDebug = true

    fun d(tag: String, msg: String, e: Throwable? = null) {
        if (isDebug) {
            Napier.d(tag = tag, message = msg, throwable = e)
        }
    }

    fun d(msg: String, e: Throwable? = null) {
        d(TAG, msg, e)
    }

    fun e(tag: String, msg: String, e: Throwable? = null) {
        Napier.e(tag = tag, message = msg, throwable = e)
    }

    fun e(msg: String, e: Throwable? = null) {
        e(TAG, msg, e)
    }
}