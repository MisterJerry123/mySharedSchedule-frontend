package com.misterjerry.mysharedschedule.domain.repository

interface SignUpRepository {
    suspend fun signUp(email: String, password: String, name: String): Result<Unit>
}