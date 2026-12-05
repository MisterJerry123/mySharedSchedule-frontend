package com.misterjerry.mysharedschedule.presentation.navigation

import kotlinx.serialization.Serializable

sealed interface Route{
    @Serializable
    object Login: Route

    @Serializable
    object MySchedule: Route

    @Serializable
    object SignUp: Route
}