package com.nodocivico.app.data.model

import java.util.Date

data class Reminder(
    val id: Int = 0,
    val reportId: Int = 0,
    val message: String = "",
    val scheduledAt: Date = Date(),
    val isActive: Boolean = true
)