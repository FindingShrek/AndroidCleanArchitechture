package com.example.employeeinfoapp.di

import android.content.Context
import com.example.employeeinfoapp.data.local.database.EmployeeDatabase
import com.example.employeeinfoapp.data.repository.EmployeeRepositoryImpl
import com.example.employeeinfoapp.domain.repository.EmployeeRepository
import com.example.employeeinfoapp.domain.usecase.GetAllEmployeesUseCase
import com.example.employeeinfoapp.domain.usecase.InsertEmployeeUseCase
import com.example.employeeinfoapp.domain.usecase.InsertSampleEmployeesUseCase

class EmployeeContainer(context: Context) {
    // Data Layer
    private val database: EmployeeDatabase = EmployeeDatabase.getDatabase(context)
    private val employeeDao = database.employeeDao()

    // Repository
    val repository: EmployeeRepository = EmployeeRepositoryImpl(employeeDao)

    // Use Cases
    val getAllEmployeesUseCase = GetAllEmployeesUseCase(repository)
    val insertEmployeeUseCase = InsertEmployeeUseCase(repository)
    val insertSampleEmployeesUseCase = InsertSampleEmployeesUseCase(repository)
}