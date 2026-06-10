package com.bodnar.lab1

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform

expect fun currentTimeZone(): String