package com.drdisagree.glasslayer.data.source

import com.drdisagree.glasslayer.BuildConfig

object ReportContract {
    const val APP_PACKAGE = BuildConfig.APPLICATION_ID
    const val SYSTEMUI_PACKAGE = "com.android.systemui"
    val APP_SCOPES = listOf("com.android.settings", "com.google.android.packageinstaller", "com.android.packageinstaller", "com.google.android.inputmethod.latin")
    const val ACTION_REPORT = "$APP_PACKAGE.action.HOOK_REPORT"
    const val ACTION_REQUEST = "$APP_PACKAGE.action.REQUEST_HOOK_REPORT"
    const val EXTRA_REPORT = "report"
}
