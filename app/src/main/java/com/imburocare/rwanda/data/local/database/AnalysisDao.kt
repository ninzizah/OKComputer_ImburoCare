package com.imburocare.rwanda.data.local.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.imburocare.rwanda.data.model.PlantAnalysis
import kotlinx.coroutines.flow.Flow

@Dao
interface AnalysisDao {
    
    @Query("SELECT * FROM plant_analysis ORDER BY analysisDate DESC")
    fun getAllAnalyses(): Flow<List<PlantAnalysis>>
    
    @Query("SELECT * FROM plant_analysis WHERE id = :id")
    suspend fun getAnalysisById(id: Long): PlantAnalysis?
    
    @Query("SELECT * FROM plant_analysis WHERE plantName LIKE :query OR diseaseName LIKE :query ORDER BY analysisDate DESC")
    fun searchAnalyses(query: String): Flow<List<PlantAnalysis>>
    
    @Query("SELECT * FROM plant_analysis WHERE plantName = :plantName ORDER BY analysisDate DESC")
    fun getAnalysesByPlant(plantName: String): Flow<List<PlantAnalysis>>
    
    @Query("SELECT * FROM plant_analysis WHERE severity = :severity ORDER BY analysisDate DESC")
    fun getAnalysesBySeverity(severity: String): Flow<List<PlantAnalysis>>
    
    @Query("SELECT COUNT(*) FROM plant_analysis")
    fun getAnalysisCount(): Flow<Int>
    
    @Query("SELECT COUNT(*) FROM plant_analysis WHERE severity = 'CRITICAL'")
    fun getCriticalCasesCount(): Flow<Int>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnalysis(analysis: PlantAnalysis): Long
    
    @Update
    suspend fun updateAnalysis(analysis: PlantAnalysis)
    
    @Delete
    suspend fun deleteAnalysis(analysis: PlantAnalysis)
    
    @Query("DELETE FROM plant_analysis WHERE id = :id")
    suspend fun deleteAnalysisById(id: Long)
    
    @Query("DELETE FROM plant_analysis")
    suspend fun deleteAllAnalyses()
}