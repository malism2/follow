package com.malism.widget.utils

actual fun getDataDir(): String {
    return System.getProperty("java.io.tmpdir")
}