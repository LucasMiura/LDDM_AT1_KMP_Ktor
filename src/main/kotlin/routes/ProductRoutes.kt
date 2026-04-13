package routes

import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import models.Product
import repository.ProductRepository

fun Route.productRoutes(repository: ProductRepository) {

    route("/products") {

        get {
            call.respond(repository.getAll())
        }

        get("/{id}") {
            val id = call.parameters["id"]!!.toInt()
            call.respond(repository.getById(id) ?: "Not Found")
        }

        post {
            val product = call.receive<Product>()
            repository.add(product)
            call.respond(product)
        }

        put("/{id}") {
            val id = call.parameters["id"]!!.toInt()
            val product = call.receive<Product>()
            repository.update(id, product)
            call.respond(product)
        }

        delete("/{id}") {
            val id = call.parameters["id"]!!.toInt()
            repository.delete(id)
            call.respond("Deleted")
        }
    }
}