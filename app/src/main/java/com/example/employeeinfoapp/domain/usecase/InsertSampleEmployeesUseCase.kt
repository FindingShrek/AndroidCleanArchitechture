package com.example.employeeinfoapp.domain.usecase

import com.example.employeeinfoapp.domain.model.Employee
import com.example.employeeinfoapp.domain.repository.EmployeeRepository

class InsertSampleEmployeesUseCase(
    private val repository: EmployeeRepository
) {
    suspend operator fun invoke() {
        val sampleEmployees = listOf(
            Employee(name = "John Doe", designation = "Software Engineer", department = "Engineer"),
            Employee(name = "Jane Smith", designation = "Product Manager", department = "Product"),
            Employee(name = "Mike Johnson", designation = "UI/UX Designer", department = "Designer"),
            Employee(name = "Sarah Williams", designation = "DevOps Engineer", department = "DevOps"),
            Employee(name = "David Brown", designation = "QA Engineer", department = "Quality Assurance"),
            Employee(name = "Emily Davis", designation = "Marketing Manager", department = "Marketing"),
            Employee(name = "Chris Wilson", designation = "Datta Analyst", department = "Analyst"),
            Employee(name = "Lisa Anderson", designation = "HR Manager", department = "Human Resources")
        )

        repository.insertAllEmployees(sampleEmployees)
    }
}