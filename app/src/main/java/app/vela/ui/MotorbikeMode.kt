package app.vela.ui

import android.content.Context
import androidx.compose.runtime.mutableStateOf
import app.vela.core.data.RoutingPrefs

/**
 * Motorbike mode: a Drive trip planned for a motorbike. It keeps the Drive route engine and its
 * live traffic, and always avoids highways, because motorbikes are not allowed on expressways in
 * Vietnam. Sticky like the travel mode itself: the mode pills write it and the next session opens
 * on it. Mirrors into [RoutingPrefs.motorbike], which the directions engine reads for planning
 * and every reroute.
 */
object MotorbikeMode {
    val on = mutableStateOf(false)

    @Volatile private var pending = false

    fun init(context: Context) {
        on.value = prefs(context).getBoolean(KEY, false)
        RoutingPrefs.motorbike = on.value
    }

    /** Switch the mode. A change is remembered until [takeChange], so a Drive trip that is
     *  already on screen is planned again for the new vehicle. */
    fun set(context: Context, value: Boolean) {
        if (on.value == value) return
        on.value = value
        RoutingPrefs.motorbike = value
        pending = true
        prefs(context).edit().putBoolean(KEY, value).apply()
    }

    /** True once after [set] changed the mode. */
    fun takeChange(): Boolean {
        val p = pending
        pending = false
        return p
    }

    private fun prefs(c: Context) = c.getSharedPreferences("vela_settings", Context.MODE_PRIVATE)

    private const val KEY = "motorbike_mode"
}
