package com.nodocivico.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reports")
data class ReportEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String = "",
    val description: String = "",
    val category: String = "",
    val priority: Int = 1,
    val location: String = "",
    val status: String = "PENDING",
    val createdAt: Long = System.currentTimeMillis(),
    val userId: Int = 0,
    val isSynced: Boolean = false
)