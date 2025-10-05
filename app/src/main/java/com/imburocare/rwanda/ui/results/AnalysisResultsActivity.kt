package com.imburocare.rwanda.ui.results

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import com.imburocare.rwanda.data.model.PlantAnalysis
import com.imburocare.rwanda.data.model.SeverityLevel
import com.imburocare.rwanda.databinding.ActivityAnalysisResultsBinding
import java.text.SimpleDateFormat
import java.util.*

class AnalysisResultsActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityAnalysisResultsBinding
    private lateinit var analysis: PlantAnalysis
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAnalysisResultsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupToolbar()
        
        analysis = intent.getParcelableExtra("analysis") ?: run {
            finish()
            return
        }
        
        displayAnalysisResults()
        setupClickListeners()
    }
    
    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Analysis Results"
    }
    
    private fun displayAnalysisResults() {
        binding.apply {
            // Load plant image
            Glide.with(this@AnalysisResultsActivity)
                .load(analysis.imageUri)
                .centerCrop()
                .into(imagePlant)
            
            // Basic information
            textPlantName.text = analysis.plantName
            textPlantNameKinyarwanda.text = analysis.plantNameKinyarwanda
            textDiseaseName.text = analysis.diseaseName
            textDiseaseNameKinyarwanda.text = analysis.diseaseNameKinyarwanda
            textConfidence.text = "${(analysis.confidence * 100).toInt()}%"
            textDate.text = formatDate(analysis.analysisDate)
            
            // Severity indicator
            val severityColor = getSeverityColor(analysis.severity)
            severityIndicator.setBackgroundColor(severityColor)
            textSeverity.text = analysis.severity.name
            textSeverityKinyarwanda.text = getSeverityKinyarwanda(analysis.severity)
            
            // Description
            textDescription.text = analysis.description
            textDescriptionKinyarwanda.text = analysis.descriptionKinyarwanda
            
            // Symptoms
            textSymptoms.text = analysis.symptoms.joinToString("\n• ", "• ")
            textSymptomsKinyarwanda.text = analysis.symptomsKinyarwanda.joinToString("\n• ", "• ")
            
            // Treatment
            textTreatment.text = analysis.treatment.joinToString("\n• ", "• ")
            textTreatmentKinyarwanda.text = analysis.treatmentKinyarwanda.joinToString("\n• ", "• ")
            
            // Prevention
            textPrevention.text = analysis.prevention.joinToString("\n• ", "• ")
            textPreventionKinyarwanda.text = analysis.preventionKinyarwanda.joinToString("\n• ", "• ")
            
            // Recommended pesticides
            textPesticides.text = analysis.recommendedPesticides.joinToString("\n• ", "• ")
            textPesticidesKinyarwanda.text = analysis.recommendedPesticidesKinyarwanda.joinToString("\n• ", "• ")
            
            // Care instructions
            textCareInstructions.text = analysis.careInstructions.joinToString("\n• ", "• ")
            textCareInstructionsKinyarwanda.text = analysis.careInstructionsKinyarwanda.joinToString("\n• ", "• ")
        }
    }
    
    private fun setupClickListeners() {
        binding.apply {
            buttonShare.setOnClickListener {
                shareAnalysis()
            }
            buttonSave.setOnClickListener {
                saveAnalysis()
            }
            buttonGetRecommendations.setOnClickListener {
                getMoreRecommendations()
            }
        }
    }
    
    private fun formatDate(date: Date): String {
        val formatter = SimpleDateFormat("MMM dd, yyyy 'at' HH:mm", Locale.getDefault())
        return formatter.format(date)
    }
    
    private fun getSeverityColor(severity: SeverityLevel): Int {
        return when (severity) {
            SeverityLevel.LOW -> android.graphics.Color.parseColor("#4CAF50") // Green
            SeverityLevel.MEDIUM -> android.graphics.Color.parseColor("#FF9800") // Orange
            SeverityLevel.HIGH -> android.graphics.Color.parseColor("#FF5722") // Deep Orange
            SeverityLevel.CRITICAL -> android.graphics.Color.parseColor("#F44336") // Red
        }
    }
    
    private fun getSeverityKinyarwanda(severity: SeverityLevel): String {
        return when (severity) {
            SeverityLevel.LOW -> "Nike"
            SeverityLevel.MEDIUM -> "Ihuriro"
            SeverityLevel.HIGH -> "Rurenzya"
            SeverityLevel.CRITICAL -> "Rurenzya rwikabije"
        }
    }
    
    private fun shareAnalysis() {
        val shareText = """
            Plant Analysis Report
            
            Plant: ${analysis.plantName} (${analysis.plantNameKinyarwanda})
            Disease: ${analysis.diseaseName} (${analysis.diseaseNameKinyarwanda})
            Confidence: ${(analysis.confidence * 100).toInt()}%
            Severity: ${analysis.severity}
            
            Description: ${analysis.description}
            
            Symptoms:
            ${analysis.symptoms.joinToString("\n• ", "• ")}
            
            Treatment:
            ${analysis.treatment.joinToString("\n• ", "• ")}
            
            Prevention:
            ${analysis.prevention.joinToString("\n• ", "• ")}
            
            Recommended Pesticides:
            ${analysis.recommendedPesticides.joinToString("\n• ", "• ")}
            
            Care Instructions:
            ${analysis.careInstructions.joinToString("\n• ", "• ")}
            
            Analyzed on: ${formatDate(analysis.analysisDate)}
        """.trimIndent()
        
        val shareIntent = Intent().apply {
            action = Intent.ACTION_SEND
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, shareText)
            putExtra(Intent.EXTRA_SUBJECT, "Plant Analysis Report - ${analysis.plantName}")
        }
        
        startActivity(Intent.createChooser(shareIntent, "Share Analysis Report"))
    }
    
    private fun saveAnalysis() {
        // Analysis is already saved in the database
        Snackbar.make(binding.root, "Analysis saved successfully", Snackbar.LENGTH_SHORT).show()
    }
    
    private fun getMoreRecommendations() {
        // This would typically make another API call for more specific recommendations
        MaterialAlertDialogBuilder(this)
            .setTitle("Additional Recommendations")
            .setMessage("For personalized recommendations based on your specific location and current weather conditions, please contact your local agricultural extension officer or visit the nearest farming cooperative.")
            .setPositiveButton("OK", null)
            .show()
    }
    
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}