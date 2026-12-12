package week14


interface PricingStrategy {
    fun calculate(price: Double): Double
}
