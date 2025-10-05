package com.imburocare.rwanda.data.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize
import java.util.Date

@Parcelize
@Entity(tableName = "plant_analysis")
data class PlantAnalysis(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val imageUri: String,
    val plantName: String,
    val plantNameKinyarwanda: String,
    val diseaseName: String,
    val diseaseNameKinyarwanda: String,
    val confidence: Float,
    val description: String,
    val descriptionKinyarwanda: String,
    val symptoms: List<String>,
    val symptomsKinyarwanda: List<String>,
    val treatment: List<String>,
    val treatmentKinyarwanda: List<String>,
    val prevention: List<String>,
    val preventionKinyarwanda: List<String>,
    val recommendedPesticides: List<String>,
    val recommendedPesticidesKinyarwanda: List<String>,
    val careInstructions: List<String>,
    val careInstructionsKinyarwanda: List<String>,
    val severity: SeverityLevel,
    val analysisDate: Date = Date(),
    val location: String? = null,
    val notes: String? = null
) : Parcelable

enum class SeverityLevel {
    LOW, MEDIUM, HIGH, CRITICAL
}

@Parcelize
data class PlantInfo(
    val name: String,
    val nameKinyarwanda: String,
    val scientificName: String,
    val description: String,
    val descriptionKinyarwanda: String,
    val commonDiseases: List<String>,
    val growingSeason: String,
    val optimalConditions: String,
    val nutritionalValue: String
) : Parcelable

@Parcelize
data class DiseaseInfo(
    val name: String,
    val nameKinyarwanda: String,
    val scientificName: String,
    val description: String,
    val descriptionKinyarwanda: String,
    val typicalSymptoms: List<String>,
    val typicalSymptomsKinyarwanda: List<String>,
    val causes: List<String>,
    val causesKinyarwanda: List<String>,
    val treatmentOptions: List<String>,
    val treatmentOptionsKinyarwanda: List<String>,
    val preventionMethods: List<String>,
    val preventionMethodsKinyarwanda: List<String>,
    val affectedPlants: List<String>,
    val severity: SeverityLevel
) : Parcelable