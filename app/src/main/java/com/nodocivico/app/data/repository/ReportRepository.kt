package com.nodocivico.app.data.repository

import androidx.lifecycle.LiveData
import com.nodocivico.app.data.ReportDao
import com.nodocivico.app.data.model.ReportEntity

class ReportRepository(private val reportDao: ReportDao) {

    val allReports: LiveData<List<ReportEntity>> = reportDao.getAllReports()
    val pendingReports: LiveData<List<ReportEntity>> = reportDao.getPendingReports()

    suspend fun insert(report: ReportEntity) {
        reportDao.insert(report)
    }

    suspend fun update(report: ReportEntity) {
        reportDao.update(report)
    }

    suspend fun delete(report: ReportEntity) {
        reportDao.delete(report)
    }

    suspend fun deleteById(id: Int) {
        reportDao.deleteById(id)
    }

    fun getReportById(id: Int): LiveData<ReportEntity> {
        return reportDao.getReportById(id)
    }

    fun getReportsByStatus(status: String): LiveData<List<ReportEntity>> {
        return reportDao.getReportsByStatus(status)
    }
}