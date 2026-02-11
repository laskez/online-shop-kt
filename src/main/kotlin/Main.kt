import models.*
import users.*
import orders.*
import results.OrderResult

fun main() {
    println("СИСТЕМА УПРАВЛЕНИЯ ЗАКАЗАМИ\n")

    val customer = Customer(1, "Иван Петров", "ivan@mail.com", "Gold")
    val admin = Admin(2, "Анна Смирнова", "admin@shop.com", "SUPER_ADMIN")

    val laptop = Product("Ноутбук", 75000.0, "Электроника")
    val mouse = Product("Мышь", 1500.0, "Электроника")
    val book = Product("Kotlin для чайников", 2000.0, "Книги")

    val order = Order(101, customer)
    order.addProduct(laptop)
    order.addProduct(mouse)
    order.addProduct(book)

    println("Создан заказ:")
    println(order)
    println("Товары в заказе:")
    order.products.forEach { println("  - $it") }

    order.setStatus(OrderStatus.PAID)
    println("\nСтатус изменен на: ${order.status.description}")

    val processor: OrderProcessor = StandardOrderProcessor()
    val result: OrderResult = processor.processOrder(order, admin)

    println("\nРезультат обработки:")
    println(result)

    println("\nВсе статусы заказов")
    OrderStatus.entries.forEach {
        println("${it.name} - ${it.description}")
    }

    println("\nПользователи")
    val users: List<User> = listOf(customer, admin)
    users.forEach { user ->
        when (user) {
            is Customer -> println("${user.name} (VIP: ${user.loyaltyLevel})")
            is Admin -> println("${user.name} (Уровень: ${user.adminLevel})")
        }
    }

    println("\nПроверка валидации")
    val emptyOrder = Order(102, customer)
    val badResult = processor.processOrder(emptyOrder, admin)
    println(badResult)
}