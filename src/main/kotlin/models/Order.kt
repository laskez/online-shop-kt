package models

import users.Customer

class Order(
    val id: Int,
    val customer: Customer
) {
    private val _products = mutableListOf<Product>()
    val products: List<Product> get() = _products.toList()

    var status: OrderStatus = OrderStatus.NEW
        private set

    var totalPrice: Double = 0.0
    private set

    fun setStatus(newStatus: OrderStatus) {
        when (status) {
            OrderStatus.DELIVERED -> throw  IllegalArgumentException("Нельзя отменить доставленный заказ")
            OrderStatus.CANCELLED -> throw IllegalArgumentException("Заказ уже отменен")
            else -> status = newStatus
        }
    }

    fun addProduct(product: Product) {
        _products.add(product)
        totalPrice += product.getPrice()
    }

    override fun toString(): String {
        return "Заказ #$id | Статус: ${status.description} | Сумма: ${"%.2f".format(totalPrice)} руб."
    }
}