package com.example.employeeinfoapp.ui.theme

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.employeeinfoapp.presentation.EmployeeUIState
import com.example.employeeinfoapp.presentation.EmployeeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeScreen(
    viewModel: EmployeeViewModel,
    modifier: Modifier = Modifier
) {
    /**
     * Collect UI state from ViewModel
     * collectAsState() automatically triggers recomposition when state changes
     */
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Employee Information",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            /**
             * Show FAB only when we have success state
             */
            if (uiState is EmployeeUIState.Success) {
                FloatingActionButton(
                    onClick = { viewModel.insertSampleEmployees() },
                    containerColor = MaterialTheme.colorScheme.primary
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add sample employee"
                    )
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            /**
             * Render UI based on current state
             */
            when (val state = uiState) {
                is EmployeeUIState.Loading -> {
                    LoadingContent()
                }
                is EmployeeUIState.Success -> {
                    if (state.employees.isEmpty()) {
                        EmptyContent()
                    } else {
                        EmployeeListContent(
                            employees = state.employees,
                            isLoading = state.isLoading
                        )
                    }
                }
                is EmployeeUIState.Error -> {
                    ErrorContent(message = state.message)
                }
            }
        }
    }
}