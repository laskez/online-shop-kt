package orders

import models.Order
import models.OrderStatus
import users.User
import users.Admin
import results.OrderResult

class StandardOrderProcessor : BaseOrderProcessor() {
    override fun processOrder(order: Order, processor: User) : OrderResult {
        return when {
            processor !is Admin -> OrderResult(
                success = false,
                orderId = order.id,
                message = "Только администратор может обрабатывать заказы"
            )
            !validateOrder(order) -> OrderResult(
                success = false,
                orderId = order.id,
                message = "Заказ пуст или имеет нулевую сумму"
            )
            !canProcess(order) -> OrderResult(
                success = false,
                orderId = order.id,
                message = "Заказ нельзя обраболтать в статусе ${order.status.description}"
            )
            else -> {
                order.setStatus(OrderStatus.PROCESSING)
                OrderResult(
                    success = true,
                    orderId = order.id,
                    message = "Заказ переведен в статус: ${order.status.description}",
                    processedBy = processor.name
                )
            }
        }
    }
}