package com.bodnar.lab1

class WasmPlatform : Platform {
    override val name: String = "Web with Kotlin/Wasm"
}

actual fun getPlatform(): Platform = WasmPlatform()

private fun getTimeZoneFromJs(): String = js("Intl.DateTimeFormat().resolvedOptions().timeZone")

actual fun currentTimeZone(): String = getTimeZoneFromJs()