package com.misterjerry.mysharedschedule.data.repository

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
    ): Result<Unit> {
        return try {
            val response: Boolean = client.post("/api/users/login") {
                setBody(LoginRequest(email, password))
            }.body()
            if(response){
                Result.success(Unit)
            }
            else{
                Result.failure(IllegalArgumentException("아이디나 비밀번호를 확인하세요"))
            }
        }catch (e: Exception){
            Result.failure(e)
        }
    }
}