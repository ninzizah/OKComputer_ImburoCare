package com.imburocare.rwanda.ui.main

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.imburocare.rwanda.data.model.PlantAnalysis
import com.imburocare.rwanda.data.model.SeverityLevel
import com.imburocare.rwanda.databinding.ItemAnalysisBinding
import java.text.SimpleDateFormat
import java.util.*

class AnalysisAdapter(
    private val onItemClick: (PlantAnalysis) -> Unit,
    private val onDeleteClick: (PlantAnalysis) -> Unit
) : ListAdapter<PlantAnalysis, AnalysisAdapter.AnalysisViewHolder>(AnalysisDiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnalysisViewHolder {
        val binding = ItemAnalysisBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return AnalysisViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: AnalysisViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    inner class AnalysisViewHolder(
        private val binding: ItemAnalysisBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(analysis: PlantAnalysis) {
            binding.apply {
                textPlantName.text = analysis.plantName
                textDiseaseName.text = analysis.diseaseName
                textDate.text = formatDate(analysis.analysisDate)
                textConfidence.text = "${(analysis.confidence * 100).toInt()}%"
                
                // Set severity indicator
                val severityColor = getSeverityColor(analysis.severity)
                severityIndicator.setBackgroundColor(severityColor)
                
                // Load image
                Glide.with(root.context)
                    .load(analysis.imageUri)
                    .centerCrop()
                    .into(imagePlant)
                
                // Set click listeners
                root.setOnClickListener {
                    onItemClick(analysis)
                }
                
                buttonDelete.setOnClickListener {
                    onDeleteClick(analysis)
                }
            }
        }
        
        private fun formatDate(date: Date): String {
            val formatter = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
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
    }
    
    private class AnalysisDiffCallback : DiffUtil.ItemCallback<PlantAnalysis>() {
        override fun areItemsTheSame(oldItem: PlantAnalysis, newItem: PlantAnalysis): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: PlantAnalysis, newItem: PlantAnalysis): Boolean {
            return oldItem == newItem
        }
    }
}