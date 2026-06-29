class Book(val title: String, val autor: String, var year: Int )

fun main() {
    val book = Book("Voina i mir", "Tolstoi", 2025)
    println("${book.title} - ${book.autor} - ${book.year} ")
}