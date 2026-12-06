package com.misterjerry.mysharedschedule.data.repository.remote

import com.misterjerry.mysharedschedule.data.dto.ChangeStatusRequest
import com.misterjerry.mysharedschedule.domain.model.UserStatus
import com.misterjerry.mysharedschedule.domain.repository.StatusRepository
import io.ktor.client.HttpClient
import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import kotlinx.coroutines.flow.Flow

class RemoteStatusRepositoryImpl(
    private val client: HttpClient
): StatusRepository {
    override fun observeMyStatus(): Flow<UserStatus> {

    }

    override suspend fun updateStatus(changeStatusRequest: ChangeStatusRequest) {
        client.patch("/api/users/status"){
            setBody(changeStatusRequest)
        }
    }

    override suspend fun changeStatusMessage(msg: String) {
        TODO("Not yet implemented")
    }
}