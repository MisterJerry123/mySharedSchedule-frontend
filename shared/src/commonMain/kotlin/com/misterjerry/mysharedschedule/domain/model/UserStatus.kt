package com.misterjerry.mysharedschedule.domain.model

data class UserStatus(
    val userId:Long,
    val name: String,
    val role: String,
    val status: StatusType,
    val statusMessage: String,
    val returnTime:String?= null,
    val todayTasks:List<String>
)