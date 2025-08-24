package com.nickdieda.room_view.presentation.login

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.nickdieda.room_view.common.ScreenRoutes
import com.nickdieda.room_view.presentation.HeadingTitle
import com.nickdieda.room_view.presentation.theme.Room_viewTheme

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun LoginScreen(nav: NavController,viewModel: LoginViewModel) {

    val state by viewModel.state.collectAsStateWithLifecycle()
    val onEvent = viewModel::onEvent





    val navigationEvent = viewModel.navigationEvent.collectAsState(initial = null)

    LaunchedEffect(navigationEvent.value) {
        when (navigationEvent.value) {
            ScreenRoutes.Dashboard.route -> {
                nav.navigate("${ScreenRoutes.Dashboard.route}/${state.username}") {
                    popUpTo(ScreenRoutes.Login.route) { inclusive = true }
                }
            }
        }
    }

    Scaffold(
    content = {paddingValues ->



    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF2196F3),
                        Color(0xFF4CAF50),
                        Color(0xFFFFC107)
                    )
            ))
            .padding(32.dp ),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        item {
            HeadingTitle(text = "Welcome User \uD83D\uDE1C")
        }
        item {
            Spacer(modifier = Modifier.size(16.dp))
        }

        item {
            OutlinedTextField(
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Username"
                    )
                },
                value =  state.username,
                onValueChange = {
                   onEvent(LoginEvent.UsernameChanged(it))
                                },

                label = { Text("Username") },
                shape = MaterialTheme.shapes.medium,
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
                maxLines = 1,
                isError =  state.isError &&  state.username.isEmpty(),
                supportingText = {
                    if ( state.isError &&  state.username.isEmpty()) {
                        Text(text = "Username cannot be empty")
                    }
                },
                modifier = Modifier
                    .padding(bottom = 8.dp)
            )
        }
        item {
            Spacer(modifier = Modifier.size(16.dp))
        }
        item {
            OutlinedTextField(
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "Password"
                    )
                },
                isError =  state.isError &&  state.password.isEmpty(),
                supportingText = {
                    if ( state.isError &&  state.password.isEmpty()) {
                        Text(text = "Password cannot be empty")
                    }
                },
                maxLines = 1,
                trailingIcon = {


                    IconButton(
                        onClick = {
                           onEvent(LoginEvent.TogglePasswordVisibility)
                        }
                    ) {
                        Icon(
                            imageVector = if ( state.isPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = if ( state.isPasswordVisible) "Hide password" else "Show password"

                        )
                    }
                },
                value =  state.password,
                onValueChange = {onEvent(LoginEvent.PasswordChanged(it)) },
                label = { Text("Password") },
                shape = MaterialTheme.shapes.medium,
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                ),
                visualTransformation = if ( state.isPasswordVisible) VisualTransformation.None
                else PasswordVisualTransformation(),
                modifier = Modifier
                    .padding(bottom = 16.dp),

                )

        }
        item {
            if (state.isError && state.passwordError.isNotEmpty()){
                Text(
                    text = state.passwordError,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(start = 16.dp)
                )
            }
        }
        item {

            Row (modifier = Modifier.padding(16.dp)){


                Text(
                    "Forgot Password?",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .clickable {

                        }

                )

                Spacer(modifier = Modifier.weight(1f))

                Button(onClick = {
                    nav.navigate(ScreenRoutes.SignUp.route)

                }
                ) {
                    Text("Sign up")
                }


            }
        }

        item {
            Spacer(modifier = Modifier.size(16.dp))

        }
        item {
            Button(
                onClick = {
                    onEvent(LoginEvent.Login)




                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 60.dp)

            ) {
                Text("Sign in"
                )
            }
        }


    }
    })

}

