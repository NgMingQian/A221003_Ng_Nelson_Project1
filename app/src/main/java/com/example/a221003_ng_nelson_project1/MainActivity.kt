package com.example.a221003_ng_nelson_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.a221003_ng_nelson_project1.ui.theme.A221003_Ng_Nelson_Project1Theme


data class Incident(
    val username: String,
    val type: String,
    val description: String
)

class MainViewModel : ViewModel() {

    var username by mutableStateOf("")
        private set

    var incidentList = mutableStateListOf<Incident>()
        private set

    fun updateUsername(name: String) {
        username = name
    }

    fun addIncident(type: String,description: String) {
        incidentList.add(Incident(username, type,description))
    }
}

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Home : Screen("home")
    object Report : Screen("report")

    object Summary : Screen("summary")

    object Detail : Screen("detail")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            A221003_Ng_Nelson_Project1Theme {

                val navController = rememberNavController()
                val viewModel: MainViewModel = viewModel()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    NavHost(
                        navController = navController,
                        startDestination = Screen.Login.route
                    ) {

                        composable(Screen.Login.route) {
                            LoginScreen {
                                viewModel.updateUsername(it)
                                navController.navigate(Screen.Home.route) {
                                    popUpTo(Screen.Login.route) { inclusive = true }
                                }
                            }
                        }

                        composable(Screen.Home.route) {
                            HomeScreen(
                                username = viewModel.username,
                                onReportClick = {
                                    navController.navigate(Screen.Report.route)
                                }
                            )
                        }

                        composable(Screen.Report.route) {
                            ReportScreen(
                                viewModel,
                                onDone = {
                                    navController.navigate(Screen.Summary.route)
                                }
                            )
                        }

                        composable(Screen.Summary.route) {
                            SummaryScreen(viewModel) { index ->
                                navController.navigate("detail/$index")
                            }
                        }

                        composable("detail/{index}") { backStackEntry ->
                            val index = backStackEntry.arguments?.getString("index")?.toInt() ?: 0
                            DetailScreen(viewModel, index)
                        }
                    }
                }
            }
        }
    }


    @Composable
    fun LoginScreen(onLoginClick: (String) -> Unit) {

        var username by remember { mutableStateOf("") }

        Box(modifier = Modifier.fillMaxSize()) {

            Image(
                painter = painterResource(id = R.drawable.background),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.3f))
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(30.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text("Community Safety Login", fontSize = 24.sp, color = Color.White)

                Spacer(modifier = Modifier.height(20.dp))

                TextField(
                    value = username,
                    onValueChange = { username = it },
                    label = { Text("Enter Your Name") }
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(onClick = {
                    onLoginClick(username)
                }) {
                    Text("Login")
                }
            }
        }
    }


    @Composable
    fun HomeScreen(
        username: String,
        onReportClick: () -> Unit
    ) {

        Box(modifier = Modifier.fillMaxSize()) {

            Image(
                painter = painterResource(id = R.drawable.background),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.3f))
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text("Welcome, $username", fontSize = 20.sp, color = Color.White)

                Button(onClick = onReportClick) {
                    Text("Report Incident")
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    FeatureBox("Police Station", R.drawable.police)
                    FeatureBox("Hospital", R.drawable.hospital)
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    FeatureBox("Fire Station", R.drawable.fire)
                    FeatureBox("Rela", R.drawable.rela)
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    FeatureBox("Embassy", R.drawable.embassy)
                }

                Spacer(modifier = Modifier.height(10.dp))

                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "App Logo",
                    modifier = Modifier.size(200.dp)
                )
            }
        }
    }

    @Composable
    fun ReportScreen(viewModel: MainViewModel, onDone: () -> Unit) {

        val incidentTypes = listOf("Robbery", "Fire", "Accident")
        var description by remember { mutableStateOf("") }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text("Report Incident", fontSize = 20.sp)

            Spacer(modifier = Modifier.height(20.dp))

            TextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Enter Description") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            incidentTypes.forEach {
                Button(
                    onClick = {
                        viewModel.addIncident(it, description)
                        description = ""
                        onDone()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(it)
                }

                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }

    @Composable
    fun FeatureBox(title: String, imageRes: Int) {

        var expanded by remember { mutableStateOf(false) }

        Card(
            modifier = Modifier.size(if (expanded) 150.dp else 130.dp),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(8.dp),
            onClick = { expanded = !expanded }
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = title,
                    modifier = Modifier.size(50.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(title)

                if (expanded) {
                    Text("Tap for help", fontSize = 12.sp)
                }
            }
        }
    }
    @Composable
    fun SummaryScreen(viewModel: MainViewModel, onItemClick: (Int) -> Unit) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Spacer(modifier = Modifier.height(10.dp))

            Text("Incident List", fontSize = 20.sp)

            Spacer(modifier = Modifier.height(20.dp))

            viewModel.incidentList.forEachIndexed { index, incident ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    elevation = CardDefaults.cardElevation(6.dp),
                    onClick = { onItemClick(index) }
                ) {

                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Type: ${incident.type}", color = Color.White)
                        Text("User: ${incident.username}", color = Color.White)
                        Text("Desc: ${incident.description}", color = Color.White)
                    }
                }
            }
        }
    }

    @Composable
    fun DetailScreen(viewModel: MainViewModel, index: Int) {

        val incident = viewModel.incidentList[index]

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text("Incident Detail", fontSize = 20.sp)

            Spacer(modifier = Modifier.height(10.dp))

            Text("User: ${incident.username}")
            Text("Type: ${incident.type}")
            Text("Description: ${incident.description}")
        }
    }
}