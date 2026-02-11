package users

data class Customer(
    override val id: Int,
    override val name: String,
    override val email: String,
    var loyaltyLevel: String
) : User(id, name, email) {
    override fun getRole(): String = "Покупатель"
}