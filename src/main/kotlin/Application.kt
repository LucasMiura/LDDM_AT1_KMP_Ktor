package com.lucasmiura

import io.ktor.server.application.*
import io.ktor.server.routing.*
import repository.ProductRepository
import repository.OrderRepository
import routes.productRoutes
import routes.orderRoutes

import io.ktor.server.plugins.openapi.*
import io.ktor.server.plugins.swagger.*

fun main(args: Array<String>): Unit = io.ktor.server.netty.EngineMain.main(args)

fun Application.module() {
    configureSerialization()
    configureMonitoring()
    configureHTTP()
    // configureRouting() // If you have a general routing config, otherwise use the specific ones below

    val productRepository = ProductRepository()
    val orderRepository = OrderRepository()

    routing {
        swaggerUI(path = "swagger", swaggerFile = "openapi/documentation.yaml")

        productRoutes(productRepository)
        orderRoutes(orderRepository)
    }
}
