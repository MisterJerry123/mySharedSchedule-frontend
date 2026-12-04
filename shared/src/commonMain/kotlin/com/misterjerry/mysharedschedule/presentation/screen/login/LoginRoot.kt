package com.misterjerry.mysharedschedule.presentation.screen.login

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun LoginRoot(
    viewModel: LoginViewModel,
    onLoginSucceeded: () -> Unit,
    onSignUpButtonClicked:()-> Unit
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(viewModel.event) {
        viewModel.event.collect {
            when (it) {
                is LoginEvent.LoginSuccess -> {
                    onLoginSucceeded()
                }
            }
        }
    }

    LoginScreen(
        state,
        onEmailChanged = {
            viewModel.onEmailChanged(it)
        },
        onPasswordChanged = {
            viewModel.onPasswordChanged(it)
        },
        onLoginButtonClicked = {
            viewModel.login()
        },
        onSignUpButtonClicked = {
            onSignUpButtonClicked()
        }
    )
}