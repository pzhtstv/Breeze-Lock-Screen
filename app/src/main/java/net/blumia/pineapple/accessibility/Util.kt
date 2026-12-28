package net.blumia.pineapple.accessibility

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.provider.Settings

// The configured list can include a service whose process is not currently bound.
fun isA11yServiceEnabled(context: Context): Boolean {
    val service = ComponentName(context, A11yService::class.java)
    val enabledServices = Settings.Secure.getString(
        context.contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
    )
    return enabledServices?.split(':')?.any {
        ComponentName.unflattenFromString(it) == service
    } == true
}

fun openSystemA11ySettings(applicationContext: Context) {
    val intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    intent.putComponent(applicationContext.packageName, A11yService::class.java)
    applicationContext.startActivity(intent)
}

private fun Intent.putComponent(pkg: String, cls: Class<*>) {
    val cs = ComponentName(pkg, cls.name).flattenToString()
    val bundle = Bundle()
    bundle.putString(":settings:fragment_args_key", cs)
    putExtra(":settings:fragment_args_key", cs)
    putExtra(":settings:show_fragment_args", bundle)
}