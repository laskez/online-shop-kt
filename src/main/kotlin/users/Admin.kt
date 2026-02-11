package users

data class Admin(
    override val id: Int,
    override val name: String,
    override val email: String,
    var adminLevel: String
) : User(id, name, email) {
    override fun getRole(): String = "Администратор"
}