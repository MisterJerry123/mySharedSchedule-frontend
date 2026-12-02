package com.misterjerry.mysharedschedule.presentation.screen.mySchedule

import com.misterjerry.mysharedschedule.domain.model.StatusType

data class MyScheduleState(
    val status : StatusType = StatusType.OFFICE,
    val returnTime:String="",
    val returnMessage: String=""
)
