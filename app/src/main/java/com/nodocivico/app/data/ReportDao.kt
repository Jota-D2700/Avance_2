package com.nodocivico.app.data

import androidx.lifecycle.LiveData
import androidx.room.*
import com.nodocivico.app.data.model.ReportEntity

@Dao
interface ReportDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(report: ReportEntity)

    @Update
    suspend fun update(report: ReportEntity)

    @Delete
    suspend fun delete(report: ReportEntity)

    @Query("SELECT * FROM reports ORDER BY createdAt DESC")
    fun getAllReports(): LiveData<List<ReportEntity>>

    @Query("SELECT * FROM reports WHERE id = :id")
    fun getReportById(id: Int): LiveData<ReportEntity>

    @Query("SELECT * FROM reports WHERE status = :status ORDER BY createdAt DESC")
    fun getReportsByStatus(status: String): LiveData<List<ReportEntity>>

    @Query("SELECT * FROM reports WHERE isSynced = 0")
    fun getPendingReports(): LiveData<List<ReportEntity>>

    @Query("DELETE FROM reports WHERE id = :id")
    suspend fun deleteById(id: Int)
}