package com.shahbaz.royalcity

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform