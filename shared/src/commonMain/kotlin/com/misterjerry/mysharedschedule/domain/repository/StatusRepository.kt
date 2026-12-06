package com.misterjerry.mysharedschedule.domain.repository

import com.misterjerry.mysharedschedule.data.dto.ChangeStatusRequest
import com.misterjerry.mysharedschedule.domain.model.StatusType
import com.misterjerry.mysharedschedule.domain.model.UserStatus
import kotlinx.coroutines.flow.Flow

interface StatusRepository {
    suspend fun updateStatus(changeStatusRequest: ChangeStatusRequest)

    suspend fun changeStatusMessage(msg: String)
    suspend fun getMyStatus(userId: Long): StatusType
}