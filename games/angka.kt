fun runAngka() {
    val rahasia = (1..100).random()
    var coba = 0
    
    println("Tebak angka antara 1 sampai 100")
    
    while (true) {
        print("Masukkan tebakan Anda: ")
        coba++
        val tebakan = readLine()!!.toInt()
        
        when {
            tebakan < rahasia -> println("Terlalu rendah!")
            tebakan > rahasia -> println("Terlalu tinggi!")
            else -> {
                println("Selamat! Anda menebak dengan benar dalam $coba percobaan.")
                break
            }
        }
    }
}