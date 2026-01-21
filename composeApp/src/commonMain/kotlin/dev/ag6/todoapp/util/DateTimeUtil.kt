package dev.ag6.todoapp.util

import kotlinx.datetime.TimeZone
import kotlinx.datetime.daysUntil
import kotlinx.datetime.number
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant



/**
 * Checks if the given epoch milliseconds fall within today or tomorrow.
 *
 * This function implicitly handles past dates: if the target date has already passed,
 * `daysUntil` will return a negative value, causing this function to return `false`.
 *
 * @param epochMillis The epoch milliseconds to check.
 * @return `true` if the date is today or tomorrow, `false` otherwise (including past dates or dates further in the future).
 */
fun calculateDaysUntil(epochMillis: Long): Int {
    val now = Instant.fromEpochMilliseconds(System.currentTimeMillis())
    val target = Instant.fromEpochMilliseconds(epochMillis)
    return now.daysUntil(target, TimeZone.currentSystemDefault())
}