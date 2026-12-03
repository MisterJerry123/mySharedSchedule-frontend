package com.misterjerry.mysharedschedule.presentation.screen.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun LoginScreen(
    state: LoginState,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onLoginButtonClicked: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("이메일")
        OutlinedTextField(value = state.email, onValueChange = { onEmailChanged(it) })
        Text("비밀번호")
        OutlinedTextField(value = state.password, onValueChange = { onPasswordChanged(it) })
        Button(onClick = { onLoginButtonClicked() }) {
            Text("로그인")
        }
    }

}

@Composable
@Preview(showBackground = true)
fun LoginScreenPreview() {
    Box(modifier = Modifier.fillMaxSize()) {
        LoginScreen(LoginState(), {}, {}, {})
    }
}