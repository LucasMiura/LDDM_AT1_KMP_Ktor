package routes

import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import models.Order
import repository.OrderRepository

fun Route.orderRoutes(repository: OrderRepository) {

    route("/orders") {

        get {
            call.respond(repository.getAll())
        }

        get("/{id}") {
            val id = call.parameters["id"]!!.toInt()
            call.respond(repository.getById(id) ?: "Not Found")
        }

        post {
            val order = call.receive<Order>()
            repository.add(order)
            call.respond(order)
        }

        put("/{id}") {
            val id = call.parameters["id"]!!.toInt()
            val order = call.receive<Order>()
            repository.update(id, order)
            call.respond(order)
        }

        delete("/{id}") {
            val id = call.parameters["id"]!!.toInt()
            repository.delete(id)
            call.respond("Deleted")
        }
    }
}