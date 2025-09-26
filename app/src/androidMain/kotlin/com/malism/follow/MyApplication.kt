package com.malism.follow

import com.malism.widget.BaseApplication
import com.malism.widget.utils.Logger

class MyApplication: BaseApplication() {
    override fun onCreate() {
        super.onCreate()
        Logger.initial(true)
        Logger.d("MyApplication onCreate")
    }
}