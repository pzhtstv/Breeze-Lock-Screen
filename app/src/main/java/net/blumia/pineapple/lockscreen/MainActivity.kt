package net.blumia.pineapple.lockscreen

import android.os.Bundle
import android.util.Log
import android.app.ActivityManager
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.distinctUntilChanged
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import net.blumia.pineapple.accessibility.AccessibilityActions
import net.blumia.pineapple.lockscreen.preferences.PreferencesKeys.EXCLUDE_FROM_RECENTS
import net.blumia.pineapple.lockscreen.preferences.PreferencesKeys.LOCK_SCREEN_METHOD
import net.blumia.pineapple.lockscreen.preferences.PreferencesKeys.USE_LAUNCHER_ICON_TO_LOCK
import net.blumia.pineapple.lockscreen.preferences.booleanPreference
import net.blumia.pineapple.lockscreen.preferences.stringPreference
import net.blumia.pineapple.lockscreen.ui.NavGraph
import net.blumia.pineapple.lockscreen.ui.theme.PineappleLockScreenTheme
import net.blumia.pineapple.lockscreen.shizuku.ShizukuLockScreenManager

// For now, extend from AppCompatActivity.
// Otherwise, setApplicationLocales will do nothing.
class MainActivity : AppCompatActivity() {

    // Return if the code should continue to run.
    private fun checkAndLockScreen(): Boolean {
        var shouldLock: Boolean
        var method: String
        runBlocking {
            shouldLock = applicationContext.booleanPreference(USE_LAUNCHER_ICON_TO_LOCK).first()
            method = applicationContext.stringPreference(LOCK_SCREEN_METHOD, "accessibility").first()
        }
        if (!shouldLock) return false

        var deepLinked = false
        intent?.data?.let { deepLinked = true }
        if (deepLinked) return false

        when (method) {
            "shizuku" -> {
                val manager = ShizukuLockScreenManager.getInstance(this)
                if (manager.isReady()) {
                    manager.lockScreen()
                    finishAffinity()
                    return true
                }
            }
            else -> {
                if (AccessibilityActions.lockScreen(this)) {
                    finishAffinity()
                    return true
                }
            }
        }
        return false
    }
    override fun onStart() {
        super.onStart()
        checkAndLockScreen()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        // Hide the card without requesting task removal on lock.
        lifecycleScope.launch {
            applicationContext.booleanPreference(EXCLUDE_FROM_RECENTS)
                .distinctUntilChanged().collect { hidden ->
                    if (isFinishing || !isTaskRoot) return@collect
                    val manager = getSystemService(ActivityManager::class.java) ?: return@collect
                    try {
                        @Suppress("DEPRECATION") // RecentTaskInfo.id also supports Android 9.
                        manager.appTasks.firstOrNull { it.taskInfo?.id == taskId }
                            ?.setExcludeFromRecents(hidden)
                    } catch (e: IllegalArgumentException) {
                        Log.d("MainActivity", "Task already gone", e)
                    }
                }
        }
        setContent {
            PineappleLockScreenTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    NavGraph()
                }
            }
        }
    }

    // Note: the Shizuku backend deliberately does NOT follow this activity's
    // lifecycle. Locking via the launcher icon finishes this activity, and the
    // UserService binding must survive that so the next icon tap still locks
    // instantly. See ShizukuLockScreenManager for its actual teardown paths.
}
