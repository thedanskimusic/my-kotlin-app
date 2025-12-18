package org.example

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.Serializable

@Serializable
data class Message(val message: String, val timestamp: Long = System.currentTimeMillis())

fun Application.module() {
    install(ContentNegotiation) {
        json()
    }
    
    routing {
        get("/api/hello") {
            call.respond(Message("Hello from Kotlin!"))
        }
    }
}

fun main() {
    embeddedServer(Netty, port = 8080, module = Application::module).start(wait = true)
}
