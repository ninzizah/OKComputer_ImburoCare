package com.imburocare.rwanda.data.remote

import com.imburocare.rwanda.data.model.*
import kotlinx.coroutines.delay
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import java.util.*

class MockApiService : ApiService {
    
    override suspend fun analyzePlantImage(
        image: MultipartBody.Part,
        location: RequestBody?,
        language: RequestBody
    ): Response<AnalysisResponse> {
        // Simulate network delay
        delay(2000)
        
        // Mock response for demonstration
        val mockAnalysis = PlantAnalysis(
            imageUri = "mock_uri",
            plantName = "Tomato",
            plantNameKinyarwanda = "Inyanya",
            diseaseName = "Blight Disease",
            diseaseNameKinyarwanda = "Indwara ya Blight",
            confidence = 0.95f,
            description = "This is a severe case of blight disease affecting the tomato plant. Early intervention is recommended to prevent spread to other plants.",
            descriptionKinyarwanda = "Iri ni cyorezo kiremereye cyo mu ndwara ya blight igaragaza inyanya. Igihugu cyateganyijwe cyifashishwa kugirango bidasakaze ku bindi bihinguwa.",
            symptoms = listOf(
                "Yellowing leaves",
                "Brown spots on leaves",
                "Wilting of plant",
                "Dark lesions on stems"
            ),
            symptomsKinyarwanda = listOf(
                "Ibirere bimenyana",
                "Amapfubya arasa ku birere",
                "Biracika",
                "Ibimenyetso bimbye ku miti"
            ),
            treatment = listOf(
                "Apply copper-based fungicide immediately",
                "Remove all affected leaves and stems",
                "Improve air circulation around plants",
                "Avoid overhead watering"
            ),
            treatmentKinyarwanda = listOf(
                "Kongeramo fungicide y'umusitari",
                "Kuramo amababi yahindutse",
                "Kongeramo umwuka",
                "Wirinde gukoresha amazi hejuru"
            ),
            prevention = listOf(
                "Practice crop rotation",
                "Maintain proper plant spacing",
                "Use disease-resistant varieties",
                "Monitor plants regularly"
            ),
            preventionKinyarwanda = listOf(
                "Guhindura ibihingwa",
                "Kureka intera nyiza",
                "Guhinga ibihugu bishimishije",
                "Kugenzura buri gihe"
            ),
            recommendedPesticides = listOf(
                "Copper oxychloride 50% WP",
                "Mancozeb 80% WP",
                "Chlorothalonil 75% WP"
            ),
            recommendedPesticidesKinyarwanda = listOf(
                "Copper oxychloride 50% WP",
                "Mancozeb 80% WP",
                "Chlorothalonil 75% WP"
            ),
            careInstructions = listOf(
                "Water at the base of plants, not on leaves",
                "Provide adequate sunlight",
                "Maintain soil moisture but avoid waterlogging",
                "Apply balanced fertilizer"
            ),
            careInstructionsKinyarwanda = listOf(
                "Koresha amazi hasi, si hejuru",
                "Tanga ibishushanyo byuzuye",
                "Kugenzura ibyatsi ariko wirinde amazi menshi",
                "Tanga imfunguzo ziringaniye"
            ),
            severity = SeverityLevel.HIGH
        )
        
        val response = AnalysisResponse(
            success = true,
            analysis = mockAnalysis,
            confidence = 0.95f,
            processingTime = 2000
        )
        
        return Response.success(response)
    }
    
    override suspend fun getPlantInfo(
        plantId: String,
        language: String
    ): Response<PlantInfoResponse> {
        delay(500)
        
        val plantInfo = com.imburocare.rwanda.data.model.PlantInfo(
            name = "Tomato",
            nameKinyarwanda = "Inyanya",
            scientificName = "Solanum lycopersicum",
            description = "Tomato is a widely cultivated fruit vegetable in Rwanda, rich in vitamins and minerals.",
            descriptionKinyarwanda = "Inyanya ni imbuto zihingwa mu Rwanda, zirimo vitamini nyinshi.",
            commonDiseases = listOf("Blight", "Wilt", "Leaf spot"),
            growingSeason = "All year round with irrigation",
            optimalConditions = "Well-drained soil, full sun, regular watering",
            nutritionalValue = "Rich in Vitamin C, lycopene, and antioxidants"
        )
        
        val response = PlantInfoResponse(
            success = true,
            plant = plantInfo
        )
        
        return Response.success(response)
    }
    
    override suspend fun getDiseaseInfo(
        diseaseId: String,
        language: String
    ): Response<DiseaseInfoResponse> {
        delay(500)
        
        val diseaseInfo = com.imburocare.rwanda.data.model.DiseaseInfo(
            name = "Blight Disease",
            nameKinyarwanda = "Indwara ya Blight",
            scientificName = "Phytophthora infestans",
            description = "A serious fungal disease affecting tomatoes and potatoes.",
            descriptionKinyarwanda = "Indwara mbi y'ibihungu igaragaza inyanya n'ibirayi.",
            typicalSymptoms = listOf("Yellowing leaves", "Brown spots", "Wilting"),
            typicalSymptomsKinyarwanda = listOf("Ibirere bimenyana", "Amapfubya arasa", "Biracika"),
            causes = listOf("Fungal infection", "Wet conditions", "Poor air circulation"),
            causesKinyarwanda = listOf("Indwara y'ibihungu", "Ibiza", "Umwuka utari uwiza"),
            treatmentOptions = listOf("Fungicide application", "Remove affected parts"),
            treatmentOptionsKinyarwanda = listOf("Kongeramo fungicide", "Kuramo ibyahindutse"),
            preventionMethods = listOf("Crop rotation", "Proper spacing", "Good drainage"),
            preventionMethodsKinyarwanda = listOf("Guhindura ibihingwa", "Intera nyiza", "Amazi akora neza"),
            affectedPlants = listOf("Tomato", "Potato"),
            severity = SeverityLevel.HIGH
        )
        
        val response = DiseaseInfoResponse(
            success = true,
            disease = diseaseInfo
        )
        
        return Response.success(response)
    }
    
    override suspend fun getCareRecommendations(
        plantType: String,
        diseaseType: String,
        severity: String,
        location: String?,
        language: String
    ): Response<CareRecommendationsResponse> {
        delay(500)
        
        val response = CareRecommendationsResponse(
            success = true,
            recommendations = listOf(
                "Apply recommended fungicide immediately",
                "Monitor weather conditions",
                "Improve farm hygiene"
            ),
            recommendationsKinyarwanda = listOf(
                "Kongeramo fungicide",
                "Kugenzura ibiza",
                "Kuzigama neza"
            ),
            pesticides = listOf(
                "Copper-based fungicides",
                "Mancozeb formulations"
            ),
            pesticidesKinyarwanda = listOf(
                "Fungicide z'umusitari",
                "Mancozeb"
            )
        )
        
        return Response.success(response)
    }
}