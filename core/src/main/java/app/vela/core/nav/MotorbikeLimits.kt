package app.vela.core.nav

/**
 * The speed a motorbike may go, as a ceiling over the limit posted for cars. The posted limit read
 * from the map is the one a car sees; Vietnam's Circular 38/2024/TT-BGTVT lets a motorbike
 * (xe mo to) go at most 60 km/h on a two-way road outside built-up areas and 50-60 inside them,
 * and a moped of up to 50 cc (xe gan may) at most 40 km/h. Without knowing the kind of road, the
 * safe ceiling is the lowest of the posted limit and the vehicle's own: a 80 km/h road reads 60.
 */
object MotorbikeLimits {
    const val MOTORBIKE_KMH = 60
    const val MOPED_KMH = 40

    fun capKmh(moped: Boolean): Int = if (moped) MOPED_KMH else MOTORBIKE_KMH

    /** [postedKmh] limited to the vehicle's ceiling. Null (no limit known) stays null. */
    fun forMotorbike(postedKmh: Double?, moped: Boolean): Double? =
        postedKmh?.let { if (it > 0.0) minOf(it, capKmh(moped).toDouble()) else it }
}
