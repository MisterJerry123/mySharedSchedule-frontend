package com.misterjerry.mysharedschedule.presentation.screen.signup

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SignUpViewModel(

) : ViewModel() {

    private val _state = MutableStateFlow(SignUpState())
    val state = _state.asStateFlow()

    fun onChangeEmail(email: String) {
        _state.value = state.value.copy(email = email)
    }

    fun onChangePassword(password: String) {
        _state.update { it.copy(password = password) }
    }
}