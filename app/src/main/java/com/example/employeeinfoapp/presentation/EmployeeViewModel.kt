package com.example.employeeinfoapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.employeeinfoapp.domain.usecase.GetAllEmployeesUseCase
import com.example.employeeinfoapp.domain.usecase.InsertEmployeeUseCase
import com.example.employeeinfoapp.domain.usecase.InsertSampleEmployeesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class EmployeeViewModel(
    private val getaAllEmployeesUseCase: GetAllEmployeesUseCase,
    private val insertEmployeeUseCase: InsertEmployeeUseCase,
    private val insertSampleEmployeesUseCase: InsertSampleEmployeesUseCase
): ViewModel() {

    private val _uiState = MutableStateFlow<EmployeeUIState>(
        EmployeeUIState.Loading
    )

    val uiState: StateFlow<EmployeeUIState> = _uiState.asStateFlow()

    init {
        loadEmployees()
    }

    private fun loadEmployees() {
        viewModelScope.launch {
            getaAllEmployeesUseCase()
                .catch { exception ->
                    // Handle errors (e.g database error)
                    _uiState.value = EmployeeUIState.Error(
                        message = exception.message ?: "Unknown error occurred"
                    )
                }
                .collect { employees ->
                    // Update UI state with loaded employees
                    _uiState.value = EmployeeUIState.Success(
                        employees = employees
                    )
                }
        }
    }

    fun insertSampleEmployees() {
        viewModelScope.launch {
            try {
                // Show loading state
                val currentState = _uiState.value
                if (currentState is EmployeeUIState.Success) {
                    _uiState.value = currentState.copy(isLoading = true)
                }
                // Insert sample data
                insertSampleEmployeesUseCase()
            } catch (e: Exception) {
                _uiState.value = EmployeeUIState.Error(
                    message = "Failed to insert employees: ${e.message}"
                )
            }
        }
    }
}