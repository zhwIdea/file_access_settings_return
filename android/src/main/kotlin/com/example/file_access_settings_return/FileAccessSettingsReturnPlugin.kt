package com.example.file_access_settings_return

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Environment
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.Manifest
import androidx.core.content.ContextCompat
import io.flutter.embedding.engine.plugins.FlutterPlugin
import io.flutter.plugin.common.MethodCall
import io.flutter.plugin.common.MethodChannel
import io.flutter.plugin.common.MethodChannel.MethodCallHandler
import io.flutter.plugin.common.MethodChannel.Result

class FileAccessSettingsReturnPlugin : FlutterPlugin, MethodCallHandler {
    private lateinit var channel: MethodChannel
    private var applicationContext: Context? = null

    companion object {
        private const val TAG = "FileAccessSettingsReturn"
        private const val PERMISSION_CHECK_INTERVAL = 200L
        @Volatile
        private var waitingForPermission = false

        @Volatile
        private var hasBroughtToFront = false

        private val permissionHandler = Handler(Looper.getMainLooper())

        @Volatile
        private var permissionCheckRunnable: Runnable? = null
    }

    override fun onAttachedToEngine(flutterPluginBinding: FlutterPlugin.FlutterPluginBinding) {
        channel = MethodChannel(flutterPluginBinding.binaryMessenger, "file_access_settings_return")
        channel.setMethodCallHandler(this)
        applicationContext = flutterPluginBinding.applicationContext
    }

    override fun onMethodCall(call: MethodCall, result: Result) {
        when (call.method) {
            "hasStoragePermission" -> {
                result.success(hasStoragePermissions())
            }
            "notifyEnterPermissionPage" -> {
                notifyEnterPermissionPage()
                result.success(null)
            }
            "cancelPermissionPolling" -> {
                cancelPermissionPolling()
                result.success(null)
            }
            else -> result.notImplemented()
        }
    }

    private fun hasStoragePermissions(): Boolean {
        val context = applicationContext ?: return false
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            Environment.isExternalStorageManager()
        } else {
            val read = ContextCompat.checkSelfPermission(context, Manifest.permission.READ_EXTERNAL_STORAGE)
            val write = ContextCompat.checkSelfPermission(context, Manifest.permission.WRITE_EXTERNAL_STORAGE)
            read == PackageManager.PERMISSION_GRANTED && write == PackageManager.PERMISSION_GRANTED
        }
    }

    private fun notifyEnterPermissionPage() {
        val context = applicationContext ?: return
        Log.d(TAG, "notifyEnterPermissionPage called")

        waitingForPermission = true
        hasBroughtToFront = false

        permissionCheckRunnable = object : Runnable {
            override fun run() {
                if (!waitingForPermission) {
                    Log.d(TAG, "Polling stopped")
                    return
                }

                val granted = try {
                    hasStoragePermissions()
                } catch (t: Throwable) {
                    Log.e(TAG, "Permission check failed", t)
                    false
                }

                Log.d(TAG, "Polling permission check, granted=$granted")

                if (granted) {
                    waitingForPermission = false
                    onPermissionGranted(context)
                } else {
                    permissionHandler.postDelayed(this, PERMISSION_CHECK_INTERVAL)
                }
            }
        }

        permissionHandler.postDelayed(permissionCheckRunnable!!, PERMISSION_CHECK_INTERVAL)
    }

    private fun onPermissionGranted(context: Context) {
        if (hasBroughtToFront) return

        hasBroughtToFront = true
        waitingForPermission = false

        Log.d(TAG, "Permission granted, bring app to front")
        bringAppToFront(context)
    }

    private fun cancelPermissionPolling() {
        Log.d(TAG, "cancelPermissionPolling")
        waitingForPermission = false
        permissionCheckRunnable?.let {
            permissionHandler.removeCallbacks(it)
        }
        permissionCheckRunnable = null
    }

    private fun bringAppToFront(context: Context) {
        try {
            val intent = context.packageManager
                .getLaunchIntentForPackage(context.packageName)
                ?.apply {
                    addFlags(
                        Intent.FLAG_ACTIVITY_CLEAR_TOP or
                                Intent.FLAG_ACTIVITY_SINGLE_TOP or
                                Intent.FLAG_ACTIVITY_NEW_TASK
                    )
                }

            if (intent != null) {
                context.startActivity(intent)
                Log.d(TAG, "Launcher activity brought to front")
            } else {
                Log.w(TAG, "Launch intent is null")
            }
        } catch (t: Throwable) {
            Log.e(TAG, "bringAppToFront error", t)
        }
    }

    override fun onDetachedFromEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        channel.setMethodCallHandler(null)
        cancelPermissionPolling()
        applicationContext = null
    }
}
