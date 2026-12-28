package net.blumia.pineapple.accessibility

import android.content.ContentProvider
import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.net.Uri
import android.os.Bundle
import android.util.Log

private const val SUCCESS = "success"

// Only the service process can access the live AccessibilityService instance.
class ActionProvider : ContentProvider() {
    override fun onCreate() = true

    override fun call(method: String, arg: String?, extras: Bundle?): Bundle {
        val success = when (method) {
            "lock" -> A11yService.instance()?.lockScreen() == true
            "power" -> A11yService.instance()?.powerDialog() == true
            "settings" -> A11yService.instance()?.quickSettings() == true
            else -> false
        }
        return Bundle().apply { putBoolean(SUCCESS, success) }
    }

    override fun query(uri: Uri, projection: Array<out String>?, selection: String?,
                       selectionArgs: Array<out String>?, sortOrder: String?): Cursor? = null
    override fun getType(uri: Uri): String? = null
    override fun insert(uri: Uri, values: ContentValues?): Uri? = null
    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<out String>?) = 0
    override fun update(uri: Uri, values: ContentValues?, selection: String?,
                        selectionArgs: Array<out String>?) = 0
}

object AccessibilityActions {
    private fun request(context: Context, method: String): Boolean {
        val uri = Uri.Builder().scheme("content")
            .authority("${context.packageName}.accessibility").build()
        return try {
            context.contentResolver.call(uri, method, null, null)?.getBoolean(SUCCESS) == true
        } catch (error: RuntimeException) {
            Log.w("AccessibilityActions", "Service process unavailable", error)
            false
        }
    }

    fun lockScreen(context: Context) = request(context, "lock")
    fun powerDialog(context: Context) = request(context, "power")
    fun quickSettings(context: Context) = request(context, "settings")
}
