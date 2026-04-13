package repository

import models.Product

class ProductRepository {

    private val products = mutableListOf<Product>()

    fun getAll() = products

    fun getById(id: Int) = products.find { it.id == id }

    fun add(product: Product) {
        products.add(product)
    }

    fun update(id: Int, product: Product) {
        delete(id)
        products.add(product)
    }

    fun delete(id: Int) {
        products.removeIf { it.id == id }
    }
}