package com.misterjerry.mysharedschedule.data.repository.remote

import com.misterjerry.mysharedschedule.data.dto.LoginRequest
import com.misterjerry.mysharedschedule.domain.repository.LoginRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class RemoteLoginRepositoryImpl(
    private val client: HttpClient

) : LoginRepository {
    override suspend fun login(
        email: String,
        password: String
    ): Result<Long> {
        return try {
            val response: Long = client.post("/api/users/login") {
                setBody(LoginRequest(email, password))
            }.body()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}