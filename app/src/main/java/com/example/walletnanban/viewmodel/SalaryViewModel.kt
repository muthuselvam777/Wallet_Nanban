package com.example.walletnanban.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.walletnanban.data.model.SalaryRequest
import com.example.walletnanban.data.remote.RetrofitInstance
import kotlinx.coroutines.launch

class SalaryViewModel : ViewModel() {

    private val api = RetrofitInstance.salaryApi

    var isSalarySet = mutableStateOf(false)
        private set

    var isLoading = mutableStateOf(false)
        private set

    fun checkSalary(userId: Long, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            isLoading.value = true
            try {
                val res = api.checkSalary(userId)
                isSalarySet.value = res.salarySet
                onResult(res.salarySet)
            } catch (e: Exception) {
                isSalarySet.value = false
                onResult(false)
            } finally {
                isLoading.value = false
            }
        }
    }

    fun saveSalary(
        userId: Long,
        salary: Int,
        userViewModel: UserViewModel,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            isLoading.value = true
            try {
                api.saveSalary(
                    userId = userId,
                    request = SalaryRequest(salary)
                )
                isSalarySet.value = true


                userViewModel.updateSalary( salary)

                onSuccess()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                isLoading.value = false
            }
        }
    }
}
