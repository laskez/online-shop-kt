package orders

import models.Order
import users.User
import results.OrderResult

interface OrderProcessor {
    fun processOrder(order: Order, processor: User): OrderResult
    fun validateOrder(order: Order): Boolean
}