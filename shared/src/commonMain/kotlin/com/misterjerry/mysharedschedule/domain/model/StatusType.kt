package com.misterjerry.mysharedschedule.domain.model

enum class StatusType(val label: String) {
    OFFICE("재실"),
    FOCUS("방해 금지"),
    MEETING("회의 중"),
    OUTSIDE("출장 중"),
    REMOTE("재택근무 중"),
    LEAVE("휴가"),
    OFF_WORK("퇴근")
}