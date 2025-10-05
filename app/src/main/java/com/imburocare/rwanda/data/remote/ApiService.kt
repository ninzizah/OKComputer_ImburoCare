package com.imburocare.rwanda.data.remote

import com.imburocare.rwanda.data.model.PlantAnalysis
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    
    @Multipart
    @POST("analyze")
    suspend fun analyzePlantImage(
        @Part image: MultipartBody.Part,
        @Part("location") location: RequestBody? = null,
        @Part("language") language: RequestBody = RequestBody.create(MultipartBody.FORM, "en")
    ): Response<AnalysisResponse>
    
    @GET("plants/{plantId}")
    suspend fun getPlantInfo(
        @Path("plantId") plantId: String,
        @Query("language") language: String = "en"
    ): Response<PlantInfoResponse>
    
    @GET("diseases/{diseaseId}")
    suspend fun getDiseaseInfo(
        @Path("diseaseId") diseaseId: String,
        @Query("language") language: String = "en"
    ): Response<DiseaseInfoResponse>
    
    @GET("recommendations")
    suspend fun getCareRecommendations(
        @Query("plant_type") plantType: String,
        @Query("disease_type") diseaseType: String,
        @Query("severity") severity: String,
        @Query("location") location: String? = null,
        @Query("language") language: String = "en"
    ): Response<CareRecommendationsResponse>
}

data class AnalysisResponse(
    val success: Boolean,
    val analysis: PlantAnalysis,
    val confidence: Float,
    val processingTime: Long
)

data class PlantInfoResponse(
    val success: Boolean,
    val plant: PlantInfo
)

data class DiseaseInfoResponse(
    val success: Boolean,
    val disease: DiseaseInfo
)

data class CareRecommendationsResponse(
    val success: Boolean,
    val recommendations: List<String>,
    val recommendationsKinyarwanda: List<String>,
    val pesticides: List<String>,
    val pesticidesKinyarwanda: List<String>
)

data class ApiError(
    val error: String,
    val message: String,
    val code: Int
)