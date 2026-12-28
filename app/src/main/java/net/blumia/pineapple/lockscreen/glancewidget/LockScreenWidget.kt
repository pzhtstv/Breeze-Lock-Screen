package net.blumia.pineapple.lockscreen.glancewidget

import android.content.Context
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.action.actionStartActivity
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.layout.ContentScale
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import net.blumia.pineapple.lockscreen.R
import net.blumia.pineapple.lockscreen.shortcuts.LockScreenShortcut

class LockScreenWidget : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            Image(
                provider = ImageProvider(R.drawable.qingfeng_lock),
                contentDescription = context.getString(R.string.shortcut_name_lock),
                contentScale = ContentScale.Fit,
                modifier = GlanceModifier.fillMaxSize()
                    .padding(4.dp)
                    .clickable(actionStartActivity<LockScreenShortcut>()),
            )
        }
    }
}

class FirstGlanceWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = LockScreenWidget()
}
