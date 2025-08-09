# LandlordApp – ViewModel, LiveData, MutableLiveData & Data Binding

## 📌 Overview
This is the **Lab 4** implementation for the LandlordApp project.  
The original `AddTenantActivity` was refactored to use **MVVM architecture** with:
- `ViewModel` for data storage and lifecycle awareness
- `LiveData` for reactive UI updates
- `MutableLiveData` for data changes
- `Data Binding` to connect the UI directly to the ViewModel

## 🛠 Technologies Used
- Android View System (XML layouts)
- ViewModel (`androidx.lifecycle`)
- LiveData & MutableLiveData
- Data Binding
- Kotlin (Kotlin DSL for Gradle)

## ⚙️ Changes Implemented
1. **Enabled Data Binding** in `build.gradle.kts`
2. **Added Lifecycle dependencies** in `libs.versions.toml` and `build.gradle.kts`
3. Created `TenantViewModel.kt` to:
   - Store and manage tenant information
   - Provide uppercase display with `map`
   - Count tenants dynamically
4. Updated `addtenant_activity.xml`:
   - Wrapped layout in `<layout>` and `<data>` tags
   - Bound TextViews to LiveData properties (`@{viewModel.tenantInfo}`, `@{viewModel.capitalizedTenantInfo}`, `@{viewModel.tenantCount}`)
5. Refactored `AddTenant.kt` to:
   - Use `DataBindingUtil` instead of `findViewById`
   - Bind ViewModel to the layout
   - Update LiveData when tenants are added
6. Added **Bonus Feature** – Tenant Counter

## 📋 Bonus Feature: Tenant Counter
The `TenantViewModel` includes:
```kotlin
private val _tenantCount = MutableLiveData(0)
val tenantCount: LiveData<Int> = _tenantCount
