package com.misterjerry.mysharedschedule.data.repository.remote

import com.misterjerry.mysharedschedule.data.dto.SignUpRequest
import com.misterjerry.mysharedschedule.domain.repository.SignUpRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class RemoteSignUpRepositoryImpl(
    private val client: HttpClient
) : SignUpRepository {

    override suspend fun signUp(
        email: String,
        password: String,
        name: String
    ): Result<Unit> {
        return try {
            val response: Long = client.post("/api/users/create") {
                setBody(SignUpRequest(email, password, name))
            }.body()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}