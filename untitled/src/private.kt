class BankAccoun{
    private var balance: Double = 0.0

    fun deposit(amount: Double){
        balance += amount
    }

    fun showBalance(){
        println(balance)
    }
}

