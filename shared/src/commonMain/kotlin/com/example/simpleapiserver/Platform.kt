package com.example.simpleapiserver

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform