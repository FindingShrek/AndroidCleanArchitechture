package com.example.employeeinfoapp.domain.repository

import com.example.employeeinfoapp.domain.model.Employee
import kotlinx.coroutines.flow.Flow

interface EmployeeRepository {
    fun getAllEmployees(): Flow<List<Employee>>
    suspend fun insertEmployee(employee: Employee)
    suspend fun insertAllEmployees(employees: List<Employee>)
}