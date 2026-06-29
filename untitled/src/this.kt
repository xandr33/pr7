class User(name: String, age: Int){
    private val name: String
    private val age: Int

    init {
        this.name = name
        this.age = age
    }

    fun showInfo(){
        println("Polzavatel: ${this.name}, age: ${this.age}")
    }

}
