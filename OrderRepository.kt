package week14



interface OrderRepository {
    fun saveOrder(itemName: String, finalPrice: Double, customerType: String)
}