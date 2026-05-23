fun runSuit() {
    val pilihan = listOf("Batu", "Gunting", "Kertas")

    println("Batu = 0 | Gunting = 1 | Kertas = 2")
    print("Masukkan pilihan Anda : ")
    val pemain = readLine()!!.toInt()
    val komputer = (0..2).random()

    println("Komputer memilih ${pilihan[komputer]}")

    when {
        pemain == komputer -> println("Seri!")
        (pemain == 0 && komputer == 1) ||
        (pemain == 1 && komputer == 2) ||
        (pemain == 2 && komputer == 0) -> println("Anda menang!")
        else -> println("Anda kalah!")
    }
}