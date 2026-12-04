package com.misterjerry.mysharedschedule.presentation.screen.signup

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState

@Composable
fun SignUpRoot(
    viewModel: SignUpViewModel,
    onSignUpSucceeded:()-> Unit
){
    val state = viewModel.state.collectAsState()
    SignUpScreen(
        state = state.value,
        onEmailChanged = {
            viewModel.onChangeEmail(it)
        },
        onPasswordChanged = {
            viewModel.onChangePassword(it)
        },
        onSignUpButtonClicked = {
            onSignUpSucceeded() //TODO 로그인 성공 실패에 따라 분기할 것
        }
    )
}