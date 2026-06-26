package com.example.employeeinfoapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.employeeinfoapp.domain.usecase.GetAllEmployeesUseCase
import com.example.employeeinfoapp.domain.usecase.InsertEmployeeUseCase
import com.example.employeeinfoapp.domain.usecase.InsertSampleEmployeesUseCase

class EmployeeViewModelFactory(
    private val getaAllEmployeesUseCase: GetAllEmployeesUseCase,
    private val insertEmployeeUseCase: InsertEmployeeUseCase,
    private val insertSampleEmployeesUseCase: InsertSampleEmployeesUseCase
): ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun<T: ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(EmployeeViewModel::class.java)) {
            return EmployeeViewModel(
                getaAllEmployeesUseCase,
                insertEmployeeUseCase,
                insertSampleEmployeesUseCase,
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel Class")
    }
}