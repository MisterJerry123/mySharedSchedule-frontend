package com.misterjerry.mysharedschedule.presentation.screen.signup

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun SignUpRoot(
    viewModel: SignUpViewModel,
    onSignUpSucceeded: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(viewModel.event) {
        viewModel.event.collect {
            when (it) {
                is SignUpEvent.SignUpSuccess -> {
                    onSignUpSucceeded()
                }
            }
        }
    }

    SignUpScreen(
        state = state,
        onEmailChanged = {
            viewModel.onChangeEmail(it)
        },
        onPasswordChanged = {
            viewModel.onChangePassword(it)
        },
        onSignUpButtonClicked = {
            viewModel.signUp()
        },
        onNameChanged = {
            viewModel.onChangeName(it)
        }
    )
}