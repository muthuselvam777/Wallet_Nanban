package com.example.walletnanban.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.walletnanban.data.model.DashboardResponse
import com.example.walletnanban.data.remote.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DashboardViewModel : ViewModel() {

    private val api = RetrofitInstance.dashboardApi

    private val _dashboard = MutableStateFlow<DashboardResponse?>(null)
    val dashboard = _dashboard.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()

    fun loadCurrent(userId: Long) {
        _loading.value = true
        viewModelScope.launch {
            try {
                _dashboard.value = api.getDashboard(userId)
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _loading.value = false
            }
        }
    }

    fun loadByMonth(userId: Long, month: Int, year: Int) {
        _loading.value = true
        viewModelScope.launch {
            try {
                _dashboard.value =
                    api.getDashboardByMonth(userId, month, year)
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _loading.value = false
            }
        }
    }
}



