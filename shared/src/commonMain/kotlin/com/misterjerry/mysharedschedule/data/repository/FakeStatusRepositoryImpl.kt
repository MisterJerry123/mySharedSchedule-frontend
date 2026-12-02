package com.misterjerry.mysharedschedule.data.repository

import com.misterjerry.mysharedschedule.domain.model.StatusType
import com.misterjerry.mysharedschedule.domain.model.UserStatus
import com.misterjerry.mysharedschedule.domain.repository.StatusRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class FakeStatusRepositoryImpl : StatusRepository {

    val myStatus = MutableStateFlow(
        UserStatus(
            userId = 1,
            name = "테스트",
            role = "개발 팀장",
            status = StatusType.OFFICE,
            statusMessage = "테스트",
            todayTasks = emptyList()
        )
    )

    override fun observeMyStatus(): Flow<UserStatus> {
        return myStatus.asStateFlow()
    }

    override suspend fun updateStatus(status: StatusType) {
        myStatus.value = myStatus.value.copy(status = status)
    }

    override suspend fun changeStatusMessage(msg: String) {
        myStatus.value = myStatus.value.copy(statusMessage = msg)
    }
}