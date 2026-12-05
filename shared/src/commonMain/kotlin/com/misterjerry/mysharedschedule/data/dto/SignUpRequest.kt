package com.misterjerry.mysharedschedule.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class SignUpRequest (
    val email:String,
    val password: String,
    val name: String
)