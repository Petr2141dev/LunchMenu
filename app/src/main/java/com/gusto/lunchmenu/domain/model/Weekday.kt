package com.gusto.lunchmenu.domain.model

sealed class Weekday(val displayName: String) {
    object Monday : Weekday("Monday")
    object Tuesday : Weekday("Tuesday")
    object Wednesday : Weekday("Wednesday")
    object Thursday : Weekday("Thursday")
    object Friday : Weekday("Friday")

    companion object {
        val values: List<Weekday> = listOf(Monday, Tuesday, Wednesday, Thursday, Friday)
    }
}