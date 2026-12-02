package com.misterjerry.mysharedschedule.presentation.screen.login

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun LoginRoot(
    viewModel: LoginViewModel = LoginViewModel()
){
    val state by viewModel.state.collectAsState()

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
    )

}