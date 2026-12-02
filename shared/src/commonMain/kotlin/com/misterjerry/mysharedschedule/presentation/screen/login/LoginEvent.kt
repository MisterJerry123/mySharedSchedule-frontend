package com.misterjerry.mysharedschedule.presentation.screen.login

sealed interface LoginEvent {
    object LoginSuccess : LoginEvent
}