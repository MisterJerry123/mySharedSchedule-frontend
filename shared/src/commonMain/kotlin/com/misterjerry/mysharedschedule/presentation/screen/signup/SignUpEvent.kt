package com.misterjerry.mysharedschedule.presentation.screen.signup

sealed interface SignUpEvent {
    object SignUpSuccess: SignUpEvent
}