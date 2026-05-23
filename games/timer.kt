fun runTimer() {
    println("Set timer berapa detik?")
    val detik = readLine()!!.toInt()
    
    for (i in detik downTo 1) {
        println("$i detik...")
        Thread.sleep(1000)
    }
    println("Timer selesai!")
}