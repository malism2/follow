package com.malism.widget.utils

import kotlinx.datetime.DatePeriod
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.LocalTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.minus
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

object DateTime {

    @OptIn(ExperimentalTime::class)
    fun toTimeString(time: String): String {
        val target = LocalDateTime.parse(time)
            .toInstant(TimeZone.currentSystemDefault())
            .toLocalDateTime(TimeZone.currentSystemDefault())
        val targetDate = target.date
        val today = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).date
        val yesterday = today.minus(DatePeriod(days = 1))

        return when {
            today == targetDate -> {
                "Today ${LocalTime(target.hour, target.minute).toString()}"
            }
            yesterday == targetDate -> {
                "Yesterday ${LocalTime(target.hour, target.minute).toString()}"
            }
            else -> {
                LocalDate(targetDate.year, targetDate.month, targetDate.day).toString()
            }
        }
    }
}