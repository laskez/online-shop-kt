package results

data class OrderResult(
    val success: Boolean,
    val orderId: Int,
    val message: String,
    val processedBy: String = "system",
    val timestamp: String = java.time.LocalDateTime.now().toString()
)