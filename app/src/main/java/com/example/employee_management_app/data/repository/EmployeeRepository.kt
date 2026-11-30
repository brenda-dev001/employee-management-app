package com.example.employee_management_app.data.repository

import androidx.room.withTransaction
import com.example.employee_management_app.data.local.EmployeeDataBase
import com.example.employee_management_app.data.local.EmployeeEntity
import com.example.employee_management_app.data.model.Employee
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class EmployeeRepository(
    private val db: FirebaseFirestore,
    private val localDataBase: EmployeeDataBase
) {

    private val employeeDao = localDataBase.EmployeeDao()

    suspend fun insertEmployee(employee: Employee){
        db.collection("employees")
            .document(employee.cpf)
            .set(employee)
            .await()
    }

    suspend fun searchEmployees(search: String) : List<Employee>{
        val list =  db.collection("employees")
            .get()
            .await()
            .toObjects(Employee::class.java)

        return if(search.isEmpty()){
            list
        }else{
            list.filter { employee ->
                employee.cpf.contains(search) ||
                employee.sector.contains(search, ignoreCase = true) ||
                employee.name.contains(search, ignoreCase = true)
            }
        }
    }

    suspend fun updateEmployee(employee: Employee){
        val employee = db.collection("employees")
            .document(employee.cpf)
            .update(
                mapOf(
                    "name" to employee.name,
                    "age" to employee.age,
                    "salary" to employee.salary,
                    "sector" to employee.sector
                )
            ).await()
    }

    suspend fun deleteEmployee(cpf: String){
        db.collection("employees")
            .document(cpf)
            .delete()
            .await()
    }

    suspend fun countEmployees(): Int{
        return db.collection("employees")
            .get()
            .await()
            .size()
    }

    suspend fun getHighestSalary() : Double{
        return db.collection("employees")
            .get()
            .await()
            .toObjects(Employee::class.java)
            .maxOfOrNull { it.salary } ?: 0.0
    }

    suspend fun getAverageAges(): Double{
        val ages =  db.collection("employees")
            .get()
            .await()
            .toObjects(Employee::class.java)
            .map { it.age }

        return if(ages.isEmpty()) 0.0 else ages.average()
    }

    suspend fun backupEmployees(){
        val employees = db.collection("employees")
            .get()
            .await()
            .toObjects(Employee::class.java)

        val backup = employees.map { employee ->
            EmployeeEntity(
                name = employee.name,
                cpf = employee.cpf,
                age = employee.age,
                sector = employee.sector,
                salary = employee.salary
            )
        }

        localDataBase.withTransaction {
            employeeDao.deleteAllEmployees()
            employeeDao.insertEmployees(backup)
        }
    }

    suspend fun getAllEmployeesLocal() : List<EmployeeEntity>{
        return employeeDao.getAll()
    }
}