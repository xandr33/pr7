class strongDevice (var name: String, var obemPamet: Int, private var kollZanetihDannih : Double, ){

    fun showInfo(){
        println("nameStorongDevce: $name, obeemPameti: $obemPamet, kollicesto zanatih dannih: $kollZanetihDannih ")
    }
    fun delit(){
        val name = ""
        obemPamet = 0
        kollZanetihDannih = 0.0
        println("nameStorongDevce: $name, obeemPameti: $obemPamet, kollicesto zanatih dannih: $kollZanetihDannih ")
    }
}

class FlashDrive(var pamat){
    fun vividflash(){

    }
}

fun main() {
    val StrongDevice = strongDevice("Devais", 12, 8.0)
    StrongDevice.showInfo()
    StrongDevice.delit()
}

