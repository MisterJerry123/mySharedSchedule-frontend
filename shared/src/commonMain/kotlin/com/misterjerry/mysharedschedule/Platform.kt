package com.misterjerry.mysharedschedule

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform