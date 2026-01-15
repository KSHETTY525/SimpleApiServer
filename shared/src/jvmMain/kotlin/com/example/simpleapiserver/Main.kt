package com.example.simpleapiserver

import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.application.*
import io.ktor.server.routing.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.Serializable

@Serializable
data class User(val id: Int, val name: String)

private val users = mutableListOf<User>()

fun main() {
    embeddedServer(Netty, port = 8080) {

        install(ContentNegotiation) {
            json()
        }

        routing {

            get("/users") {
                call.respond(users)
            }

            post("/users") {
                val user = call.receive<User>()
                users.add(user)
                call.respond("User added")
            }

            put("/users/{id}") {
                val id = call.parameters["id"]?.toIntOrNull()
                val updatedUser = call.receive<User>()

                if (id == null) {
                    call.respond("Invalid ID")
                    return@put
                }

                val index = users.indexOfFirst { it.id == id }
                if (index != -1) {
                    users[index] = updatedUser
                    call.respond("User updated")
                } else {
                    call.respond("User not found")
                }
            }

            delete("/users/{id}") {
                val id = call.parameters["id"]?.toIntOrNull()

                if (id == null) {
                    call.respond("Invalid ID")
                    return@delete
                }

                val removed = users.removeIf { it.id == id }
                if (removed) {
                    call.respond("User deleted")
                } else {
                    call.respond("User not found")
                }
            }
        }

    }.start(wait = true)
}
