package com.misterjerry.mysharedschedule.data.repository.remote

import com.misterjerry.mysharedschedule.data.dto.ChangeStatusRequest
import com.misterjerry.mysharedschedule.domain.model.StatusType
import com.misterjerry.mysharedschedule.domain.repository.StatusRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.patch
import io.ktor.client.request.setBody

class RemoteStatusRepositoryImpl(
    private val client: HttpClient
): StatusRepository {
    override suspend fun updateStatus(changeStatusRequest: ChangeStatusRequest) {
        client.patch("/api/users/status"){
            setBody(changeStatusRequest)
        }
    }

    override suspend fun getMyStatus(userId: Long): StatusType {
        val response = client.get("/api/users/${userId}/status")
            .body<String>().trim().removeSurrounding("\"")
        return runCatching {
            StatusType.valueOf(response)
        }.getOrDefault(StatusType.OFF_WORK)

    }

    override suspend fun changeStatusMessage(msg: String) {
        println(msg)
    }
}