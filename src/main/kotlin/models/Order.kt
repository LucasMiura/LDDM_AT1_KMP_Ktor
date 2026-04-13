package models

import kotlinx.serialization.Serializable

@Serializable
data class Order(
    val id: Int,
    val productId: Int,
    val quantity: Int
)