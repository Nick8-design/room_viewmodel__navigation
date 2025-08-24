package com.nickdieda.room_view.presentation.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.nickdieda.room_view.presentation.HeadingTitle
import com.nickdieda.room_view.presentation.login.LoginScreen
import com.nickdieda.room_view.presentation.theme.Room_viewTheme

@Composable
fun DashBoardScreen(username: String?,nav: NavController,viewModel: DashboardViewModel) {


    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        if (username != null) {
            viewModel.getUserDetails(username)
        }
    }






    Scaffold (
                        content = { paddingValues ->
                            LazyColumn(
                                modifier = Modifier.fillMaxSize().padding(paddingValues),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                item {
                                    HeadingTitle(text = "Hi $state.username \uD83E\uDD2D")
                                }
                            }
                        }
                            )



                }





