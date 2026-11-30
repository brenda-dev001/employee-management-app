package com.example.employee_management_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CloudQueue
import androidx.compose.material.icons.filled.People
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.employee_management_app.ui.theme.Primary
import com.example.employee_management_app.ui.theme.Purple80
import com.example.employee_management_app.ui.theme.Surface

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeStatisticsScreen(
    onHomeScreenClick: () -> Unit,
    onBackupScreen: () -> Unit,
    viewModel: EmployeeViewModel
){

    Column(
        modifier = Modifier.fillMaxSize()
            .background(color = Surface),
    ) {
        TopAppBar(
            title = { Text("Employees Statistics", fontSize = 19.sp, fontWeight = FontWeight.Bold) },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Primary,
                titleContentColor = Surface
            )
        )

        LaunchedEffect(Unit) {
            viewModel.countEmployees()
        }

        LaunchedEffect(Unit) {
            viewModel.getHighestSalary()
        }

        LaunchedEffect(Unit) {
            viewModel.averageAges()
        }

        Spacer(modifier = Modifier.size(10.dp))

        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Column(modifier = Modifier.fillMaxWidth(.8f)
                .border(2.dp, Primary, RoundedCornerShape(7.dp))
                .padding(10.dp),
            ) {
                Row() {
                    Text(text = "Media age: ", fontSize = 17.sp)
                    Text(text = viewModel.avarageAges.toString(), fontSize = 17.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.size(10.dp))
                Row() {
                    Text(text = "Highest salary: ", fontSize = 17.sp)
                    Text(text = viewModel.highestSalary.toString(), fontSize = 17.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.size(10.dp))
                Row() {
                    Text(text = "Employees quantity: ", fontSize = 17.sp)
                    Text(text = viewModel.count.toString(), fontSize = 17.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Column(modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Bottom)
        {
            Spacer(Modifier.size(20.dp))
            Row(modifier = Modifier.fillMaxWidth()
                .background(color = Surface)
                .padding(top = 5.dp, bottom = 5.dp, start = 10.dp, end = 10.dp),
                horizontalArrangement = Arrangement.SpaceAround
            )
            {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Button(onClick = {onHomeScreenClick()},
                        modifier = Modifier.width(90.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Purple80,
                            contentColor = Primary,
                            disabledContainerColor = Color.Transparent
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.People,
                            contentDescription = "Icon people"
                        )
                    }
                    Text(text = "Employees", color = Primary, fontWeight = FontWeight.Bold)
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Button(onClick = {onBackupScreen()},
                        modifier = Modifier.width(90.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Purple80,
                            contentColor = Primary,
                            disabledContainerColor = Color.Transparent
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.CloudQueue,
                            contentDescription = "Icon cloud"
                        )
                    }
                    Text(text = "Backup", color = Primary, fontWeight = FontWeight.Bold)
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Button(onClick = {},
                        modifier = Modifier.width(90.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Purple80,
                            contentColor = Primary,
                            disabledContainerColor = Color.Transparent
                        ),
                        enabled = false
                    ) {
                        Icon(
                            imageVector = Icons.Default.BarChart,
                            contentDescription = "Icon statistics"
                        )
                    }
                    Text(text = "Statistics", color = Primary, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}