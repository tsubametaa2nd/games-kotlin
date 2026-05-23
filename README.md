# Kotlin Game Collection

Sebuah aplikasi interaktif yang menghadirkan koleksi permainan seru berbasis command-line, dikembangkan menggunakan bahasa pemrograman Kotlin.

## 📋 Daftar Isi

- [Deskripsi Proyek](#-deskripsi-proyek)
- [Fitur Utama](#-fitur-utama)
- [Struktur Proyek](#-struktur-proyek)
- [Persyaratan Sistem](#-persyaratan-sistem)
- [Instalasi](#-instalasi)
- [Cara Menjalankan](#-cara-menjalankan)
- [Panduan Permainan](#-panduan-permainan)
- [Format Data](#-format-data)

---

## 📖 Deskripsi Proyek

**Kotlin Game Collection** adalah proyek pembelajaran pemrograman yang menggabungkan konsep dasar Kotlin dengan berbagai jenis permainan sederhana. Aplikasi ini dirancang untuk memahami:

- Fungsi dan modularitas kode
- Input/output di terminal
- Pengolahan data dengan List dan String
- Pembacaan file JSON
- Logika permainan dan kontrol alur program

Proyek ini cocok untuk pembelajaran pemrograman tingkat dasar hingga menengah.

---

## ✨ Fitur Utama

### 1. **Tebak Angka** 🎯

Pemain menebak angka rahasia antara 1-100 dengan panduan "Terlalu Tinggi" atau "Terlalu Rendah".

- Menghitung jumlah percobaan
- Feedback real-time

### 2. **Kalkulator** 🧮

Kalkulator sederhana dengan operasi dasar: tambah, kurang, kali, bagi.

- Input dua bilangan desimal
- Pilih operator
- Hasil perhitungan langsung

### 3. **Suit (Batu-Gunting-Kertas)** ✋

Permainan klasik Batu-Gunting-Kertas melawan komputer.

- Pilihan: Batu (0), Gunting (1), Kertas (2)
- AI acak komputer
- Hasil: Menang, Kalah, atau Seri

### 4. **Timer Hitung Mundur** ⏱️

Pengatur waktu yang menghitung mundur dari detik yang ditentukan pemain.

- Input jumlah detik
- Countdown otomatis setiap detik
- Notifikasi selesai

### 5. **Kuis Interaktif** ❓

Kuis pilihan ganda dengan soal-soal yang dimuat dari file JSON.

- Scoring otomatis
- Pesan feedback per soal
- Hasil akhir dengan persentase

---

## 📁 Struktur Proyek

```
kotlin/
├── main.kt                 # Entry point - Menu utama
├── quiz.json               # Data soal kuis (format JSON)
├── README.md               # File dokumentasi ini
├── games/
│   ├── angka.kt            # Game tebak angka
│   ├── kalkulator.kt       # Game kalkulator
│   ├── suit.kt             # Game batu-gunting-kertas
│   ├── timer.kt            # Game timer countdown
│   └── quiz.kt             # Game kuis + JSON parser
└── .idea/                  # Konfigurasi IDE (IntelliJ/Android Studio)
```

---

## 🔧 Persyaratan Sistem

Untuk menjalankan proyek ini, Anda memerlukan:

- **Java Development Kit (JDK)** 8 atau lebih baru
- **Kotlin Compiler** 1.9.x atau lebih baru
- **Text Editor** (VS Code, IntelliJ IDEA, dll)
- **Terminal/PowerShell** untuk menjalankan perintah

**Verifikasi instalasi:**

```bash
java -version
kotlinc -version
```

---

## 📥 Instalasi

### Langkah 1: Download Kotlin Compiler

Jika belum ada, download dari [kotlin.org](https://kotlinlang.org/docs/command-line.html)

**Atau** menggunakan package manager:

```bash
# Windows (dengan Chocolatey)
choco install kotlin

# macOS (dengan Homebrew)
brew install kotlin

# Linux
sudo apt-get install kotlin
```

### Langkah 2: Kloning/Download Proyek

```bash
cd c:\path\to\project
git clone <repository-url>
cd kotlin
```

### Langkah 3: Verifikasi Struktur File

Pastikan semua file ada:

- ✅ main.kt
- ✅ quiz.json
- ✅ games/angka.kt
- ✅ games/kalkulator.kt
- ✅ games/suit.kt
- ✅ games/timer.kt
- ✅ games/quiz.kt

---

## 🚀 Cara Menjalankan

### Opsi 1: Menggunakan Kotlin Compiler

```bash
cd c:\project-uta\kotlin
kotlinc main.kt games/*.kt -include-runtime -d app.jar
java -jar app.jar
```

### Opsi 2: Menjalankan Langsung (jika sudah dikompilasi)

```bash
cd c:\project-uta\kotlin
java -jar app.jar
```

### Opsi 3: Melalui IDE

- **IntelliJ IDEA**: File > Open Project > Pilih folder kotlin > Run main.kt
- **VS Code**: Gunakan extension Kotlin, buka main.kt, klik Run

---

## 🎮 Panduan Permainan

### Menu Utama

Saat aplikasi dijalankan, Anda akan melihat:

```
Pilih permainan:
1. Tebak Angka
2. Kalkulator
3. Suit
4. Timer
5. Kuis
0. Keluar
Masukkan pilihan:
```

### Tebak Angka (1)

```
Tebak angka antara 1 sampai 100
Masukkan tebakan Anda: 50
Terlalu tinggi!
Masukkan tebakan Anda: 25
...
Selamat! Anda menebak dengan benar dalam 7 percobaan.
```

### Kalkulator (2)

```
angka pertama: 10
Operator (+, -, *, /): +
angka kedua: 5
Hasil: 15.0
```

### Suit (3)

```
Batu = 0 | Gunting = 1 | Kertas = 2
Masukkan pilihan Anda: 0
Komputer memilih Gunting
Anda menang!
```

### Timer (4)

```
Set timer berapa detik? 5
5 detik...
4 detik...
3 detik...
2 detik...
1 detik...
Timer selesai!
```

### Kuis (5)

```
Soal 1: Ibu kota Indonesia adalah?
1. Jakarta
2. Bandung
3. Surabaya
4. Medan
Jawaban Anda (1-4): 1
Benar!

Hasil Akhir
Skor Anda: 3/3
```

---

## 📊 Format Data

### File quiz.json

Data kuis disimpan dalam format JSON dengan struktur:

```json
[
  {
    "id": 1,
    "pertanyaan": "Ibu kota Indonesia adalah?",
    "opsi": ["Jakarta", "Bandung", "Surabaya", "Medan"],
    "jawaban_benar": 0
  },
  {
    "id": 2,
    "pertanyaan": "2 + 2 = ?",
    "opsi": ["3", "4", "5", "6"],
    "jawaban_benar": 1
  }
]
```

**Penjelasan:**

- `id`: Nomor soal (unik)
- `pertanyaan`: Isi pertanyaan
- `opsi`: Array pilihan jawaban (index 0 adalah opsi pertama)
- `jawaban_benar`: Index jawaban benar (0-based)

### Menambah Soal Baru

Edit `quiz.json` dan tambahkan object baru sebelum kurung tutup:

```json
,
{
  "id": 3,
  "pertanyaan": "Soal Anda?",
  "opsi": ["Pilihan 1", "Pilihan 2", "Pilihan 3", "Pilihan 4"],
  "jawaban_benar": 0
}
```

---

## 📝 Konsep Pembelajaran

### Kotlin Concepts yang Diterapkan

| Fitur        | Konsep Kotlin                       |
| ------------ | ----------------------------------- |
| Menu pilihan | when/else, readLine()               |
| Tebak Angka  | while loop, random(), conditional   |
| Kalkulator   | operator, toDouble(), when          |
| Suit         | List, random(), logic operators     |
| Timer        | for loop, Thread.sleep()            |
| Kuis         | data class, file I/O, regex parsing |

### Teknik Pemrograman

✅ Modularitas (fungsi terpisah per game)
✅ Input/Output handling
✅ Parsing JSON manual (tanpa library eksternal)
✅ Error handling dasar
✅ Type safety dengan type hints

---

## 🐛 Troubleshooting

### Masalah: "File quiz.json tidak ditemukan"

**Solusi:** Pastikan Anda menjalankan aplikasi dari folder root proyek (`kotlin/`), bukan dari subfolder `games/`.

### Masalah: "Unresolved reference" di IDE

**Solusi:**

- Reload window IDE
- Pastikan JDK sudah dikonfigurasi di IDE
- Compile ulang proyek

### Masalah: Input tidak terdeteksi

**Solusi:** Pastikan Anda menekan Enter setelah menginput jawaban.

---

## 🎓 Pengembangan Lebih Lanjut

Ide untuk membuat proyek lebih menarik:

- ✨ Tambah lebih banyak game
- ✨ Simpan high score ke file
- ✨ Tambah level kesulitan
- ✨ Buat UI berbasis GUI (JavaFX)
- ✨ Database untuk menyimpan progress pemain
- ✨ Multiplayer support

---

**Selamat bermain dan belajar! 🚀**
