package com.misterjerry.mysharedschedule.domain.repository

import com.misterjerry.mysharedschedule.data.dto.ChangeStatusRequest
import com.misterjerry.mysharedschedule.domain.model.UserStatus
import kotlinx.coroutines.flow.Flow

interface StatusRepository {
    fun observeMyStatus(): Flow<UserStatus>
    suspend fun updateStatus(changeStatusRequest: ChangeStatusRequest)

    suspend fun changeStatusMessage(msg: String)
}