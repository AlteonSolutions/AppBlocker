package com.alteon.appgate

/**
 * How long a grant of video time really lasts. A 1-hour grant usually comes before the kids have
 * picked a show, so "1 hour" ended five minutes into the last episode they chose. Only the 1-hour
 * grant gets a few minutes on top for picking; every other grant, Sicko Mode included, is exact, by
 * the parent's choice. The
 * buttons keep their round numbers either way.
 */
object GrantPolicy {

    /** Time to pick a show, added to the [PICK_A_SHOW_FOR_MINUTES] grant only. */
    const val PICK_A_SHOW_MS = 5 * 60_000L
    const val PICK_A_SHOW_FOR_MINUTES = 60

    /** When a grant of [minutes] made at [now] ends. Never shortens a grant already running longer. */
    fun grantUntil(currentUntil: Long, minutes: Int, now: Long): Long =
        maxOf(currentUntil, now + minutes * 60_000L + if (minutes == PICK_A_SHOW_FOR_MINUTES) PICK_A_SHOW_MS else 0L)
}
