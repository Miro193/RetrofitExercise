package com.examle.retrofitexercise.model

import android.util.Log
import com.examle.retrofitexercise.data.WikiRepository
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.examle.retrofitexercise.data.DataProvider
import com.examle.retrofitexercise.data.President
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class PresViewModel : ViewModel() {
    private val repository: WikiRepository = WikiRepository()

    var presidents = mutableStateListOf<President>()
    var wikiUiState = mutableStateMapOf<String, Int>()
        private set
    var loadingState = mutableStateMapOf<String, Boolean>()

    init {
        presidents.addAll(DataProvider.presidents)
    }
    fun getHits(name: String) {
        loadingState[name] = true
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val serverResp = repository.hitCountCheck(name)
                val hits = serverResp.query.searchinfo.totalhits

                wikiUiState[name] = hits
            } catch (e: Exception) {
                Log.e("API_ERROR", "Failed to fetch hits: ${e.message}")
            } finally {
                loadingState[name] = false
            }
        }
    }
}