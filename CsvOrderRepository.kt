package week14


import java.io.File

class CsvOrderRepository(
    private val file: File = File("orders.csv")
) : OrderRepository {
    override fun saveOrder(itemName: String, finalPrice: Double, customerType: String) {
        file.outputStream().bufferedWriter().use { writer ->
            writer.append("$itemName,$finalPrice,$customerType\n")
        }
    }
}