package com.malism.widget.utils

import com.malism.widget.BaseApplication

actual fun getDataDir(): String {
    return BaseApplication.instance.filesDir.absolutePath
}