package com.misterjerry.mysharedschedule.domain.repository

interface LoginRepository {
    suspend fun login(email: String, password: String): Result<Unit>
}