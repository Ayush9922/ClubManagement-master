package com.ruuha.bmscms

import android.app.Application
import co.uk.rushorm.android.AndroidInitializeConfig
import co.uk.rushorm.core.Rush
import co.uk.rushorm.core.RushCore
import java.util.ArrayList

class Event : Application() {
    override fun onCreate() {
        super.onCreate()
        val rushClasses: MutableList<Class<out Rush>> = ArrayList()
        rushClasses.add(EventHelper::class.java)
        val config = AndroidInitializeConfig(applicationContext, rushClasses)
        RushCore.initialize(config)
    }
}
