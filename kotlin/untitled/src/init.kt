class Product(val name: String, var price: Double){
    init {
        if (price < 0){
            price = 0.0
        }
    }
}