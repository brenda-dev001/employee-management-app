package com.example.employee_management_app.ui.screens

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.employee_management_app.data.local.EmployeeEntity
import com.example.employee_management_app.data.model.Employee
import com.example.employee_management_app.data.repository.EmployeeRepository
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.launch

class EmployeeViewModel(
    val repository: EmployeeRepository
) : ViewModel(){

    var message by mutableStateOf("")
        private set
    var listEmployees by mutableStateOf<List<Employee>>(emptyList())
        private set

    var listEmployeesLocal by mutableStateOf<List<EmployeeEntity>>(emptyList())
        private set
    var employee by mutableStateOf<Employee?>(null)
    var count by mutableIntStateOf(0)
        private set

    var highestSalary by mutableDoubleStateOf(0.0)
        private set

    var avarageAges by mutableDoubleStateOf(0.0)
        private set

    fun insertEmployee(employee: Employee){
        viewModelScope.launch {
            try {
                repository.insertEmployee(employee)
                message = "Employee registered!"

            }catch (e: FirebaseFirestoreException){
                Log.e("EmployeeViewModel", "Firestore error!", e)
            }catch (e: Exception){
                Log.e("EmployeeViewModel", "Unexpected error!", e)
            }
        }
    }

    fun searchEmployees(search: String){
        viewModelScope.launch {
            try {
                listEmployees = repository.searchEmployees(search)
            }catch(e: FirebaseFirestoreException){
                Log.e("EmployeeViewModel", "Firestore error!", e)
            }catch (e: Exception){
                Log.e("EmployeeViewModel", "Unexpected error!", e)
            }
        }
    }

    fun updateEmployee(employeeUpdate: Employee){
        viewModelScope.launch {
            try {
                repository.updateEmployee(employeeUpdate)
                message = "Employee update successfully!"

            }catch (e: Exception){
                message = "Error updating employee!"
                Log.e("EmployeeViewModel", "Unexpected error!", e)
            }
        }
    }

    fun deleteEmployee(cpf: String){
        viewModelScope.launch {
            try {
                repository.deleteEmployee(cpf)
                listEmployees = listEmployees.filter {
                    it.cpf != cpf
                }
                message = "Employee deleted successfully!"
            }catch (e: Exception){
                Log.e("EmployeeViewModel", "Unexpected error!", e)
            }
        }
    }

    fun backupEmployees(){
        viewModelScope.launch {
            try {
                repository.backupEmployees()
                listEmployeesLocal = repository.getAllEmployeesLocal()
            }catch (e : Exception){
                Log.e("EmployeeViewModel", "Unexpected error!", e)
            }
        }
    }

    fun getAllEmployeesLocal(){
        viewModelScope.launch {
            try {
                listEmployeesLocal = repository.getAllEmployeesLocal()
            }catch (e : Exception){
                Log.e("EmployeeViewModel", "Unexpected error!", e)
            }
        }
    }

    fun countEmployees(){
        viewModelScope.launch {
            try {
                count = repository.countEmployees()

            }catch (e : Exception){
                Log.e("EmployeeViewModel", "Unexpected error!", e)
            }
        }
    }

    fun getHighestSalary(){
        viewModelScope.launch {
            try {
                highestSalary = repository.getHighestSalary()
            }catch (e : Exception){
                Log.e("EmployeeViewModel", "Unexpected error!", e)
            }
        }
    }

    fun averageAges(){
        viewModelScope.launch {
            try {
                avarageAges = repository.getAverageAges()
            }catch (e : Exception){
                Log.e("EmployeeViewModel", "Unexpected error!", e)
            }
        }
    }

    fun clearMessage(){
        message = ""
    }
}