package com.misterjerry.mysharedschedule.presentation.screen.signup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.misterjerry.mysharedschedule.domain.repository.SignUpRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SignUpViewModel(
    private val repository: SignUpRepository
) : ViewModel() {

    private val _state = MutableStateFlow(SignUpState())
    val state = _state.asStateFlow()

    private val _event = MutableSharedFlow<SignUpEvent>()
    val event = _event.asSharedFlow()

    fun onChangeEmail(email: String) {
        _state.value = state.value.copy(email = email)
    }

    fun onChangePassword(password: String) {
        _state.update { it.copy(password = password) }
    }

    fun onChangeName(name: String) {
        _state.update { it.copy(name = name) }
    }

    fun signUp() {
        viewModelScope.launch {
            repository.signUp(state.value.email, state.value.password, state.value.name)
                .onSuccess {
                    _event.emit(SignUpEvent.SignUpSuccess)
                }
                .onFailure {
                    println("회원가입 실패")
                }

        }

    }
}