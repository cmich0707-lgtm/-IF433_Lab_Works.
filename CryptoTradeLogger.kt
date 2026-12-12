

import java.io.File
import java.io.FileNotFoundException

// 1. Model Data
data class TradeRecord(
    val id: Int,
    val symbol: String,
    val type: String,
    val margin: Double,
    val pnl: Double
)


// 2. Serialization (Extension Function)
fun fromCsvTrade(line: String): TradeRecord? {
    if (line.isBlank()) return null

    return try {
        val parts = line.split(",")
        if (parts.size != 5) {
            throw IllegalArgumentException("Jumlah kolom tidak sesuai")
        }

        val id = parts[0].trim().toInt()
        val symbol = parts[1].trim()
        val type = parts[2].trim()
        val margin = parts[3].trim().toDouble()
        val pnl = parts[4].trim().toDouble()

        TradeRecord(
            id = id,
            symbol = symbol,
            type = type,
            margin = margin,
            pnl = pnl
        )
    } catch (e: Exception) {
        println("(Log) Data korup diabaikan: $line")
        null
    }
}

// 5. Write System
fun saveTrades(trades: List<TradeRecord>, path: String) {
    File(path).printWriter().use { writer ->
        trades.forEach { trade ->
            writer.println(trade.toCsv())
        }
    }
}

// 6. Load System (Safe Skip)
fun loadTrades(path: String): List<TradeRecord> {
    return try {
        File(path).readLines().mapNotNull { fromCsvTrade(it) }
    } catch (e: FileNotFoundException) {
        println("(Log) File tidak ditemukan: $path. Mengembalikan list kosong.")
        emptyList()
    }
}

fun main() {
    val filePath = "crypto_trades.csv"

    // 7. Data simulasi awal
    val simulatedTrades = listOf(
        TradeRecord(id = 1, symbol = "BTCUSDT", type = "Long", margin = 500.0, pnl = 45.5),
        TradeRecord(id = 2, symbol = "ETHUSDT", type = "Short", margin = 300.0, pnl = -12.25),
        TradeRecord(id = 3, symbol = "SOLUSDT", type = "Long", margin = 200.0, pnl = 18.75)
    )
    saveTrades(simulatedTrades, filePath)

    // 8. Inject baris data korup untuk menguji robustness
    File(filePath).appendText("CORRUPT_ID,DOGEUSDT,Hold,XX,YY\n")

    // 9. Load data & hitung total PnL bersih
    val loadedData = loadTrades(filePath)
    val totalPnl = loadedData.sumOf { it.pnl }

    // 10. Cetak seluruh entri transaksi valid & ringkasan total PnL
    println("=== DAFTAR TRANSAKSI VALID ===")
    loadedData.forEach { trade ->
        println("ID: ${trade.id} | Symbol: ${trade.symbol} | Type: ${trade.type} | Margin: ${trade.margin} | PnL: ${trade.pnl}")
    }
    println("==== TOTAL PnL BERSIH: $totalPnl ====")
}

