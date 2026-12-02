package com.misterjerry.mysharedschedule.data.repository

import com.misterjerry.mysharedschedule.domain.repository.LoginRepository

class FakeLoginRepositoryImpl: LoginRepository {
    override suspend fun login(
        email: String,
        password: String
    ): Result<Unit> {
        return if(email=="test123@test.com" && password=="testtest"){
            Result.success(Unit)
        }
        else{
            Result.failure(IllegalArgumentException("아이디와 비밀번호를 확인하세요."))
        }
    }
}