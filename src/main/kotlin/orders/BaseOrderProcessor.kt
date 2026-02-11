package orders

import models.Order
import models.OrderStatus

abstract class BaseOrderProcessor : OrderProcessor {
    override fun validateOrder(order: Order): Boolean {
        return order.products.isNotEmpty() && order.totalPrice > 0
    }

    protected fun canProcess(order: Order): Boolean {
        return order.status == OrderStatus.PAID || order.status == OrderStatus.NEW
    }
}