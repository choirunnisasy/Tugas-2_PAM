package id.ac.nim123140136.newsfeed

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform