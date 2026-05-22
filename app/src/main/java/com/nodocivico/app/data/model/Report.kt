package com.nodocivico.app.data.model

import java.util.Date

data class Report(
    val id: Int = 0,
    val title: String = "",
    val description: String = "",
    val category: Category? = null,
    val priority: Int = 1,
    val location: String = "",
    val status: ReportStatus = ReportStatus.PENDING,
    val createdAt: Date = Date(),
    val userId: Int = 0
)