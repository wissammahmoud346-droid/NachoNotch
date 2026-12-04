package com.xda.nachonotch.util

import android.util.Log
import com.xda.nachonotch.BuildConfig

/** Keeps diagnostics on-device; this fork does not upload crash or usage telemetry. */
object LoggingBugsnag {
    fun leaveBreadcrumb(
        message: String,
        metadata: Map<String, Any?>? = null,
        error: Throwable? = null,
    ) {
        if (BuildConfig.DEBUG) {
            Log.d("NachoNotch", "$message, $metadata", error)
        }
    }
}
