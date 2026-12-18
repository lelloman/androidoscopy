package com.lelloman.androidoscopy.session

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build

private const val ACCESS_LOCAL_NETWORK = "android.permission.ACCESS_LOCAL_NETWORK"

internal const val LOCAL_NETWORK_NOT_DECLARED =
    "This app targets SDK 37 or higher, so it must declare local network access. Add this to its AndroidManifest.xml: " +
        "<uses-permission android:name=\"$ACCESS_LOCAL_NETWORK\" />"
internal const val LOCAL_NETWORK_NOT_GRANTED = "Grant local network access, then start the session."

/** Why a session cannot use the local network, or null when it can. */
internal fun localNetworkProblem(deviceSdk: Int, targetSdk: Int, granted: () -> Boolean, declared: () -> Boolean): String? = when {
    // Below target 37 access comes with INTERNET, unless the app declares the permission.
    deviceSdk < 37 || targetSdk < 37 || granted() -> null
    declared() -> LOCAL_NETWORK_NOT_GRANTED
    else -> LOCAL_NETWORK_NOT_DECLARED
}

internal fun Context.localNetworkProblem(): String? = localNetworkProblem(
    deviceSdk = Build.VERSION.SDK_INT,
    targetSdk = applicationInfo.targetSdkVersion,
    granted = { checkSelfPermission(ACCESS_LOCAL_NETWORK) == PackageManager.PERMISSION_GRANTED },
    declared = {
        packageManager.getPackageInfo(packageName, PackageManager.GET_PERMISSIONS)
            .requestedPermissions.orEmpty().contains(ACCESS_LOCAL_NETWORK)
    },
)
