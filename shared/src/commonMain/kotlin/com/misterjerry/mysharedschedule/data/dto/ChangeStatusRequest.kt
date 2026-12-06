package com.misterjerry.mysharedschedule.data.dto

import com.misterjerry.mysharedschedule.domain.model.StatusType
import kotlinx.serialization.Serializable

@Serializable
data class ChangeStatusRequest(
    val userId:Long,
    val status: StatusType
)
