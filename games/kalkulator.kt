fun runKalkulator() {
    println("angka pertama : ")
    val a = readLine()!!.toDouble()
    println("Operator (+, -, *, /) : ")
    val operator = readLine()!!
    println("angka kedua : ")
    val b = readLine()!!.toDouble()

    when (operator) {
        "+" -> println("Hasil: ${a + b}")
        "-" -> println("Hasil: ${a - b}")
        "*" -> println("Hasil: ${a * b}")
        "/" -> println("Hasil: ${a / b}")
        else -> println("Operator tidak valid")
    }
}