fun main() {
	while (true) {
		println("Pilih permainan:")
		println("1. Tebak Angka")
		println("2. Kalkulator")
		println("3. Suit")
		println("4. Timer")
		println("5. Kuis")
		println("0. Keluar")
		print("Masukkan pilihan: ")

		when (readLine()?.trim()) {
			"1" -> runAngka()
			"2" -> runKalkulator()
			"3" -> runSuit()
			"4" -> runTimer()
			"5" -> runQuiz()
			"0" -> {
				println("Sampai jumpa!")
				return
			}
			else -> println("Pilihan tidak valid.")
		}

		println()
	}
}
