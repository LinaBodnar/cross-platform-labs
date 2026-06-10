package com.bodnar.lab1

import java.util.TimeZone as JavaTimeZone

class JVMPlatform : Platform {
    override val name: String = "Java ${System.getProperty("java.version")}"
}

actual fun getPlatform(): Platform = JVMPlatform()

actual fun currentTimeZone(): String = JavaTimeZone.getDefault().id