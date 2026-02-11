package models

class Product(
    private val name: String,
    private val price: Double,
    private val category: String
) {
    fun getName() = name
    fun getPrice() = price
    fun getCategory() = category

    override fun toString(): String {
        return "$name (${"%.2f".format(price)} руб.)"
    }
}