package repository

import models.Order

class OrderRepository {

    private val orders = mutableListOf<Order>()

    fun getAll() = orders

    fun getById(id: Int) = orders.find { it.id == id }

    fun add(order: Order) {
        orders.add(order)
    }

    fun update(id: Int, order: Order) {
        delete(id)
        orders.add(order)
    }

    fun delete(id: Int) {
        orders.removeIf { it.id == id }
    }
}