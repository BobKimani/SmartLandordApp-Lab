package com.example.navigationuidemo2

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.map

class TenantViewModel : ViewModel() {

    // Stores tenant info text
    private val _tenantInfo = MutableLiveData("")
    val tenantInfo: LiveData<String> = _tenantInfo

    // Capitalized version for UI display
    val capitalizedTenantInfo: LiveData<String> = tenantInfo.map {
        it.uppercase()
    }

    // Tenant counter
    private val _tenantCount = MutableLiveData(0)
    val tenantCount: LiveData<Int> = _tenantCount

    fun addTenant(name: String, unit: String, rent: String) {
        val newEntry = "Name: $name\nUnit: $unit\nRent: $rent\n\n"
        _tenantInfo.value = (_tenantInfo.value ?: "") + newEntry
        _tenantCount.value = (_tenantCount.value ?: 0) + 1
    }
}