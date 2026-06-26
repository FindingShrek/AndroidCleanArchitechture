package com.example.employeeinfoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.employeeinfoapp.di.EmployeeContainer
import com.example.employeeinfoapp.presentation.EmployeeViewModel
import com.example.employeeinfoapp.presentation.EmployeeViewModelFactory
import com.example.employeeinfoapp.ui.theme.EmployeeInfoAppTheme
import com.example.employeeinfoapp.ui.theme.EmployeeScreen

class MainActivity : ComponentActivity() {
    private lateinit var employeeContainer: EmployeeContainer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize dependency container
        employeeContainer = EmployeeContainer(applicationContext)

        enableEdgeToEdge()
        setContent {
            EmployeeInfoAppTheme {
                // Create ViewModel with dependencies
                val viewModel: EmployeeViewModel = viewModel(
                    factory = EmployeeViewModelFactory(
                        getaAllEmployeesUseCase = employeeContainer.getAllEmployeesUseCase,
                        insertEmployeeUseCase = employeeContainer.insertEmployeeUseCase,
                        insertSampleEmployeesUseCase = employeeContainer.insertSampleEmployeesUseCase
                    )
                )

                // Render UI
                EmployeeScreen(viewModel = viewModel)
            }
        }
    }
}