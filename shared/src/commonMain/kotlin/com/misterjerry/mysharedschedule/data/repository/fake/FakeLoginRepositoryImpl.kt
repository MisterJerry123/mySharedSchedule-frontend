package com.misterjerry.mysharedschedule.data.repository.fake

import com.misterjerry.mysharedschedule.domain.repository.LoginRepository

class FakeLoginRepositoryImpl : LoginRepository {
    override suspend fun login(
        email: String,
        password: String
    ): Result<Long> {
        return if (email == "test" && password == "test") {
            Result.success(1)
        } else {
            Result.failure(IllegalArgumentException("아이디와 비밀번호를 확인하세요."))
        }
    }
}