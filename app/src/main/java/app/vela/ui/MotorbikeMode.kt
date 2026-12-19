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

    /** Also offer a route that prefers small roads and alleys (hem). Off by default. */
    val smallRoads = mutableStateOf(false)

    /** A moped of up to 50 cc (xe gan may): its ceiling is 40 km/h, a motorbike's is 60. */
    val moped = mutableStateOf(false)

    /** Spoken motorbike notices: the mode at the start of a drive, and the motorbike speed ceiling
     *  in the over-the-limit alert. On by default; they only speak while the mode is on. */
    val voice = mutableStateOf(true)

    @Volatile private var pending = false

    fun init(context: Context) {
        on.value = prefs(context).getBoolean(KEY, false)
        RoutingPrefs.motorbike = on.value
        smallRoads.value = prefs(context).getBoolean(KEY_SMALL_ROADS, false)
        RoutingPrefs.motorbikeSmallRoads = smallRoads.value
        moped.value = prefs(context).getBoolean(KEY_MOPED, false)
        voice.value = prefs(context).getBoolean(KEY_VOICE, true)
    }

    fun setSmallRoads(context: Context, value: Boolean) {
        smallRoads.value = value
        RoutingPrefs.motorbikeSmallRoads = value
        prefs(context).edit().putBoolean(KEY_SMALL_ROADS, value).apply()
    }

    fun setMoped(context: Context, value: Boolean) {
        moped.value = value
        prefs(context).edit().putBoolean(KEY_MOPED, value).apply()
    }

    fun setVoice(context: Context, value: Boolean) {
        voice.value = value
        prefs(context).edit().putBoolean(KEY_VOICE, value).apply()
    }

    /** The posted limit as a rider sees it: capped to the vehicle's ceiling while the mode is on. */
    fun limitFor(postedKmh: Double?): Double? =
        if (on.value) app.vela.core.nav.MotorbikeLimits.forMotorbike(postedKmh, moped.value) else postedKmh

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
    private const val KEY_SMALL_ROADS = "motorbike_small_roads"
    private const val KEY_MOPED = "motorbike_moped_50cc"
    private const val KEY_VOICE = "motorbike_voice"
}
