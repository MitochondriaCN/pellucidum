package ink.qingshuige.pellucidum

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform