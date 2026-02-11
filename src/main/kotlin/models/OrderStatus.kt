package models

enum class OrderStatus(val description: String) {
    NEW("Новый заказ"),
    PAID("Оплачен"),
    PROCESSING("В обработке"),
    SHIPPED("Отправлен"),
    DELIVERED("Доставлен"),
    CANCELLED("Отменен")
}