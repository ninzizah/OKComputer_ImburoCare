package com.imburocare.rwanda.ui.main

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.imburocare.rwanda.ImburoCareApplication
import com.imburocare.rwanda.data.model.PlantAnalysis
import com.imburocare.rwanda.data.repository.AnalysisRepository
import com.imburocare.rwanda.utils.Resource
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import java.io.File

class MainViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: AnalysisRepository = 
        (application as ImburoCareApplication).repository
    
    private val _analyses = MutableLiveData<List<PlantAnalysis>>()
    val analyses: LiveData<List<PlantAnalysis>> = _analyses
    
    private val _analysisResult = MutableLiveData<Resource<PlantAnalysis>>()
    val analysisResult: LiveData<Resource<PlantAnalysis>> = _analysisResult
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage
    
    init {
        loadAllAnalyses()
    }
    
    fun loadAllAnalyses() {
        viewModelScope.launch {
            repository.getAllAnalyses().collect { analyses ->
                _analyses.postValue(analyses)
            }
        }
    }
    
    fun analyzePlantImage(imageFile: File, location: String? = null, language: String = "en") {
        viewModelScope.launch {
            _isLoading.postValue(true)
            _errorMessage.postValue(null)
            
            repository.analyzePlantImage(imageFile, location, language).collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        _isLoading.postValue(true)
                    }
                    is Resource.Success -> {
                        _isLoading.postValue(false)
                        val analysis = resource.data?.analysis
                        if (analysis != null) {
                            saveAnalysis(analysis)
                            _analysisResult.postValue(Resource.Success(analysis))
                        } else {
                            _errorMessage.postValue("Analysis failed: No data received")
                            _analysisResult.postValue(Resource.Error("No data received"))
                        }
                    }
                    is Resource.Error -> {
                        _isLoading.postValue(false)
                        _errorMessage.postValue(resource.message)
                        _analysisResult.postValue(Resource.Error(resource.message ?: "Unknown error"))
                    }
                }
            }
        }
    }
    
    fun saveAnalysis(analysis: PlantAnalysis) {
        viewModelScope.launch {
            try {
                repository.insertAnalysis(analysis)
                loadAllAnalyses()
            } catch (e: Exception) {
                _errorMessage.postValue("Failed to save analysis: ${e.message}")
            }
        }
    }
    
    fun deleteAnalysis(analysis: PlantAnalysis) {
        viewModelScope.launch {
            try {
                repository.deleteAnalysis(analysis)
                loadAllAnalyses()
            } catch (e: Exception) {
                _errorMessage.postValue("Failed to delete analysis: ${e.message}")
            }
        }
    }
    
    fun searchAnalyses(query: String) {
        viewModelScope.launch {
            repository.searchAnalyses(query).collect { analyses ->
                _analyses.postValue(analyses)
            }
        }
    }
    
    fun getAnalysesByPlant(plantName: String) {
        viewModelScope.launch {
            repository.getAnalysesByPlant(plantName).collect { analyses ->
                _analyses.postValue(analyses)
            }
        }
    }
    
    fun getAnalysesBySeverity(severity: String) {
        viewModelScope.launch {
            repository.getAnalysesBySeverity(severity).collect { analyses ->
                _analyses.postValue(analyses)
            }
        }
    }
    
    fun clearErrorMessage() {
        _errorMessage.postValue(null)
    }
}