package com.nodocivico.app.ui.report

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.nodocivico.app.data.AppDatabase
import com.nodocivico.app.data.model.ReportEntity
import com.nodocivico.app.data.repository.ReportRepository
import kotlinx.coroutines.launch

class ReportViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ReportRepository
    val allReports: LiveData<List<ReportEntity>>
    val pendingReports: LiveData<List<ReportEntity>>

    init {
        val dao = AppDatabase.getDatabase(application).reportDao()
        repository = ReportRepository(dao)
        allReports = repository.allReports
        pendingReports = repository.pendingReports
    }

    fun insert(report: ReportEntity) = viewModelScope.launch {
        repository.insert(report)
    }

    fun update(report: ReportEntity) = viewModelScope.launch {
        repository.update(report)
    }

    fun delete(report: ReportEntity) = viewModelScope.launch {
        repository.delete(report)
    }

    fun deleteById(id: Int) = viewModelScope.launch {
        repository.deleteById(id)
    }

    fun getReportById(id: Int): LiveData<ReportEntity> {
        return repository.getReportById(id)
    }

    fun getReportsByStatus(status: String): LiveData<List<ReportEntity>> {
        return repository.getReportsByStatus(status)
    }
}