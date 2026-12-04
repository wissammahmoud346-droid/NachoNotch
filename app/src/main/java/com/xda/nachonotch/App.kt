package com.xda.nachonotch

import android.app.Application
import android.content.ComponentName
import android.content.pm.PackageManager
import android.hardware.display.DisplayManager
import android.view.Display
import com.xda.nachonotch.util.cachedRotation
import com.xda.nachonotch.util.mainHandler
import com.xda.nachonotch.util.refreshScreenSize
import com.xda.nachonotch.util.rotation
import com.xda.nachonotch.util.updateServiceState

class App : Application() {
    private val displayManager by lazy { getSystemService(DisplayManager::class.java) }

    val rotationWatchers = object : ArrayList<(Int) -> Unit>() {
        override fun add(element: (Int) -> Unit): Boolean {
            element.invoke(cachedRotation)
            return super.add(element)
        }
    }

    private val displayListener = object : DisplayManager.DisplayListener {
        override fun onDisplayAdded(displayId: Int) = Unit
        override fun onDisplayRemoved(displayId: Int) = Unit

        override fun onDisplayChanged(displayId: Int) {
            if (displayId != Display.DEFAULT_DISPLAY) return

            val newRotation = displayManager.getDisplay(Display.DEFAULT_DISPLAY)?.rotation ?: return
            if (newRotation != cachedRotation) {
                cachedRotation = newRotation
                refreshScreenSize()
                rotationWatchers.forEach { it.invoke(newRotation) }
            }
        }
    }

    override fun onCreate() {
        super.onCreate()

        refreshScreenSize()
        cachedRotation = rotation
        displayManager.registerDisplayListener(displayListener, mainHandler)

        updateServiceState()

        val component = ComponentName(this, MainActivity::class.java)

        if (packageManager.getComponentEnabledSetting(component) != PackageManager.COMPONENT_ENABLED_STATE_ENABLED) {
            packageManager.setComponentEnabledSetting(
                component,
                PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
                PackageManager.DONT_KILL_APP
            )
        }

    }
}
