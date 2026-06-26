package com.example.employeeinfoapp.data.mapper

import com.example.employeeinfoapp.data.local.entity.EmployeeEntity
import com.example.employeeinfoapp.domain.model.Employee

/**
 * Convert Room entity to domain model
 */
fun EmployeeEntity.toDomainModel(): Employee {
    return Employee(
        id = this.id,
        name = this.name,
        designation = this.designation,
        department = this.department
    )
}

/**
 * Convert domain model to Room entity
 */
fun Employee.toEntity(): EmployeeEntity {
    return EmployeeEntity(
        id = this.id,
        name = this.name,
        designation = this.designation,
        department = this.department
    )
}

/**
 * Extension function to convert List<EmployeeEnity> to List<Employee>
 */
fun List<EmployeeEntity>.toDomainModels(): List<Employee> {
    return this.map { it.toDomainModel() }
}

/**
 * Extension function to convert List<Employee> to List<EmployeeEnity>
 */
fun List<Employee>.toEntities(): List<EmployeeEntity> {
    return this.map { it.toEntity() }
}