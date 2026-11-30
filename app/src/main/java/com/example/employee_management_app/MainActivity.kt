package com.example.employee_management_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.room.Room
import com.example.employee_management_app.data.local.EmployeeDataBase
import com.example.employee_management_app.data.repository.EmployeeRepository
import com.example.employee_management_app.ui.navigation.AppNavigation
import com.example.employee_management_app.ui.screens.EmployeeViewModel
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {

    private lateinit var employeeViewModel: EmployeeViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = FirebaseFirestore.getInstance()
        val localDataBase = Room.databaseBuilder(
            applicationContext,
            EmployeeDataBase::class.java,
            "employees"
        ).build()
        val repository = EmployeeRepository(db, localDataBase)
        employeeViewModel = EmployeeViewModel(repository)

        setContent {
            AppNavigation(employeeViewModel)
        }
    }
}

