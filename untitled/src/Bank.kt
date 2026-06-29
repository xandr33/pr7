

class BankAccount{
    var owner: String ="neizvestno"
    var balans: Double = 0.0

    fun deposit(amount: Double){
        balans += amount
    }

    fun withdraw(amount: Double){
        balans -= amount
    }
}

fun main() {

}
