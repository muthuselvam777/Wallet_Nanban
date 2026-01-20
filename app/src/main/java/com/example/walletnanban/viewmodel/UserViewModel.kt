package com.example.walletnanban.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.walletnanban.data.model.UserProfile
import com.example.walletnanban.data.model.UpdateProfileRequest
import com.example.walletnanban.data.remote.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    private val api = RetrofitInstance.userApi

    private val _userId = MutableStateFlow<Long?>(null)
    val userId = _userId.asStateFlow()

    private val _salary = MutableStateFlow(0)
    val salary = _salary.asStateFlow()

    private val _profile = MutableStateFlow<UserProfile?>(null)
    val profile = _profile.asStateFlow()

    fun setUserId(id: Long) {
        _userId.value = id
    }

    fun updateSalary(newSalary: Int) {
        _salary.value = newSalary
    }

    fun loadUser(userId: Long) {
        viewModelScope.launch {
            try {
                val user = api.getUser(userId)
                _salary.value = user.salary
                _profile.value = user
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun updateProfile(
        userId: Long,
        fullName: String,
        phone: String,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            try {
                api.updateProfile(
                    userId,
                    UpdateProfileRequest(fullName, phone)
                )
                loadUser(userId)
                onSuccess()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
