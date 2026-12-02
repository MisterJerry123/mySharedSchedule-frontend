package com.misterjerry.mysharedschedule.domain.repository

import com.misterjerry.mysharedschedule.domain.model.StatusType
import com.misterjerry.mysharedschedule.domain.model.UserStatus
import kotlinx.coroutines.flow.Flow

interface StatusRepository {
    fun observeMyStatus(): Flow<UserStatus>
    suspend fun updateStatus(status: StatusType)

    suspend fun changeStatusMessage(msg: String)
}