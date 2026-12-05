package com.misterjerry.mysharedschedule.presentation.screen.signup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun SignUpScreen(
    state: SignUpState,
    onEmailChanged:(String)->Unit,
    onPasswordChanged:(String)->(Unit),
    onNameChanged:(String)->(Unit),
    onSignUpButtonClicked:()-> Unit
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
        Text("이름")
        OutlinedTextField(value = state.name, onValueChange = { onNameChanged(it) })
        Spacer(modifier = Modifier.height(10.dp))
        Button(onClick = { onSignUpButtonClicked() }){
            Text("회원가입")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SignUpScreenPreview() {
    SignUpScreen(
        state = SignUpState(),
        onEmailChanged = {},
        onPasswordChanged = {},
        onSignUpButtonClicked = {},
        onNameChanged = {},
    )

}