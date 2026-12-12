package week14



class VipPricing : PricingStrategy {
    override fun calculate(price: Double): Double = price * 0.90
}