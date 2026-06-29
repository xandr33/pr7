class Point(val x: Int, val y: Int){
    constructor(value: Int) : this(value,value)
}

fun main() {
    val firs = Point(3,7)
    val second = Point(5)

    println("${firs.x},${second.y}")
    println("${second.x},${firs.y}")
}