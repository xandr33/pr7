class Techer {
    var name: String = "Неизвесьно"
    var age: Int = 0

    fun showInfo(){
        println("Ychitel: $name, vozrast: $age")
    }
}
fun main() {
    val Techer = Techer()
    Techer.name = "Alexandr"
    Techer.age = 50
    Techer.showInfo()
}