package com.imburocare.rwanda

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.imburocare.rwanda.data.local.database.AppDatabase
import com.imburocare.rwanda.data.repository.AnalysisRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class ImburoCareApplication : Application() {
    
    private val applicationScope = CoroutineScope(SupervisorJob())
    
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { AnalysisRepository(database.analysisDao()) }
    
    override fun onCreate() {
        super.onCreate()
        instance = this
    }
    
    companion object {
        lateinit var instance: ImburoCareApplication
            private set
    }
}