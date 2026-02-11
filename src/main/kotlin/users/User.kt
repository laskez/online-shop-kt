package users

sealed class User (
    open  val id: Int,
    open val name: String,
    open val email: String
) {
    abstract fun getRole(): String

    override fun toString(): String {
        return "${getRole()}: $name"
    }
}