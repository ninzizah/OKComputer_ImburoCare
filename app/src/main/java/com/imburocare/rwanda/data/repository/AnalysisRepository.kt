package com.imburocare.rwanda.data.repository

import androidx.lifecycle.LiveData
import com.imburocare.rwanda.data.local.database.AnalysisDao
import com.imburocare.rwanda.data.model.PlantAnalysis
import com.imburocare.rwanda.data.remote.*
import com.imburocare.rwanda.data.remote.ApiService
import com.imburocare.rwanda.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import javax.inject.Inject

class AnalysisRepository @Inject constructor(
    private val analysisDao: AnalysisDao,
    private val apiService: ApiService
) {
    
    fun getAllAnalyses(): Flow<List<PlantAnalysis>> = analysisDao.getAllAnalyses()
    
    suspend fun getAnalysisById(id: Long): PlantAnalysis? = analysisDao.getAnalysisById(id)
    
    fun searchAnalyses(query: String): Flow<List<PlantAnalysis>> = analysisDao.searchAnalyses(query)
    
    fun getAnalysesByPlant(plantName: String): Flow<List<PlantAnalysis>> = 
        analysisDao.getAnalysesByPlant(plantName)
    
    fun getAnalysesBySeverity(severity: String): Flow<List<PlantAnalysis>> = 
        analysisDao.getAnalysesBySeverity(severity)
    
    fun getAnalysisCount(): Flow<Int> = analysisDao.getAnalysisCount()
    
    fun getCriticalCasesCount(): Flow<Int> = analysisDao.getCriticalCasesCount()
    
    suspend fun insertAnalysis(analysis: PlantAnalysis): Long = 
        analysisDao.insertAnalysis(analysis)
    
    suspend fun updateAnalysis(analysis: PlantAnalysis) = analysisDao.updateAnalysis(analysis)
    
    suspend fun deleteAnalysis(analysis: PlantAnalysis) = analysisDao.deleteAnalysis(analysis)
    
    suspend fun deleteAnalysisById(id: Long) = analysisDao.deleteAnalysisById(id)
    
    suspend fun deleteAllAnalyses() = analysisDao.deleteAllAnalyses()
    
    suspend fun analyzePlantImage(
        imageFile: File,
        location: String? = null,
        language: String = "en"
    ): Flow<Resource<AnalysisResponse>> = flow {
        try {
            emit(Resource.Loading())
            
            val requestFile = imageFile.asRequestBody("image/jpeg".toMediaTypeOrNull())
            val imagePart = MultipartBody.Part.createFormData("image", imageFile.name, requestFile)
            
            val locationPart = location?.let {
                MultipartBody.Part.createFormData("location", it)
            }
            
            val languagePart = MultipartBody.Part.createFormData("language", language)
            
            val response = apiService.analyzePlantImage(imagePart, locationPart, languagePart)
            
            if (response.isSuccessful && response.body() != null) {
                emit(Resource.Success(response.body()!!))
            } else {
                emit(Resource.Error(response.message() ?: "Unknown error occurred"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Network error occurred"))
        }
    }
    
    suspend fun getPlantInfo(
        plantId: String,
        language: String = "en"
    ): Flow<Resource<PlantInfoResponse>> = flow {
        try {
            emit(Resource.Loading())
            
            val response = apiService.getPlantInfo(plantId, language)
            
            if (response.isSuccessful && response.body() != null) {
                emit(Resource.Success(response.body()!!))
            } else {
                emit(Resource.Error(response.message() ?: "Unknown error occurred"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Network error occurred"))
        }
    }
    
    suspend fun getDiseaseInfo(
        diseaseId: String,
        language: String = "en"
    ): Flow<Resource<DiseaseInfoResponse>> = flow {
        try {
            emit(Resource.Loading())
            
            val response = apiService.getDiseaseInfo(diseaseId, language)
            
            if (response.isSuccessful && response.body() != null) {
                emit(Resource.Success(response.body()!!))
            } else {
                emit(Resource.Error(response.message() ?: "Unknown error occurred"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Network error occurred"))
        }
    }
    
    suspend fun getCareRecommendations(
        plantType: String,
        diseaseType: String,
        severity: String,
        location: String? = null,
        language: String = "en"
    ): Flow<Resource<CareRecommendationsResponse>> = flow {
        try {
            emit(Resource.Loading())
            
            val response = apiService.getCareRecommendations(
                plantType, diseaseType, severity, location, language
            )
            
            if (response.isSuccessful && response.body() != null) {
                emit(Resource.Success(response.body()!!))
            } else {
                emit(Resource.Error(response.message() ?: "Unknown error occurred"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Network error occurred"))
        }
    }
}