package com.imburocare.rwanda.ui.history

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.imburocare.rwanda.databinding.ActivityHistoryBinding
import com.imburocare.rwanda.ui.main.AnalysisAdapter
import com.imburocare.rwanda.ui.main.MainViewModel

class HistoryActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityHistoryBinding
    private lateinit var viewModel: MainViewModel
    private lateinit var analysisAdapter: AnalysisAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupToolbar()
        setupViewModel()
        setupRecyclerView()
        setupSearchView()
        setupFilters()
        observeData()
    }
    
    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Analysis History"
    }
    
    private fun setupViewModel() {
        viewModel = ViewModelProvider(this)[MainViewModel::class.java]
    }
    
    private fun setupRecyclerView() {
        analysisAdapter = AnalysisAdapter(
            onItemClick = { analysis ->
                // Open analysis details
                val intent = Intent(this, AnalysisResultsActivity::class.java).apply {
                    putExtra("analysis", analysis)
                }
                startActivity(intent)
            },
            onDeleteClick = { analysis ->
                viewModel.deleteAnalysis(analysis)
            }
        )
        
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@HistoryActivity)
            adapter = analysisAdapter
        }
    }
    
    private fun setupSearchView() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }
            
            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText.isNullOrEmpty()) {
                    viewModel.loadAllAnalyses()
                } else {
                    viewModel.searchAnalyses(newText)
                }
                return true
            }
        })
    }
    
    private fun setupFilters() {
        binding.chipGroupFilters.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                binding.chipAll.id -> viewModel.loadAllAnalyses()
                binding.chipLow.id -> viewModel.getAnalysesBySeverity("LOW")
                binding.chipMedium.id -> viewModel.getAnalysesBySeverity("MEDIUM")
                binding.chipHigh.id -> viewModel.getAnalysesBySeverity("HIGH")
                binding.chipCritical.id -> viewModel.getAnalysesBySeverity("CRITICAL")
            }
        }
    }
    
    private fun observeData() {
        viewModel.analyses.observe(this) { analyses ->
            analysisAdapter.submitList(analyses)
            updateEmptyState(analyses.isEmpty())
        }
    }
    
    private fun updateEmptyState(isEmpty: Boolean) {
        binding.emptyStateLayout.visibility = if (isEmpty) View.VISIBLE else View.GONE
        binding.recyclerView.visibility = if (isEmpty) View.GONE else View.VISIBLE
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