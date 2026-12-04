package com.itera.pam.p10

actual fun getPlatformName(): String = "Desktop JVM ${System.getProperty("java.version")}"

actual val GEMINI_API_KEY: String = System.getenv("GEMINI_API_KEY") ?: ""
