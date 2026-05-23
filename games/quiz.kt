import java.io.File

data class Soal(
    val id: Int,
    val pertanyaan: String,
    val opsi: List<String>,
    val jawaban_benar: Int
)

fun runQuiz() {
    var jsonFile = File("quiz.json")

    if (!jsonFile.exists()) {
        val fallback = File("../quiz.json")
        if (fallback.exists()) {
            jsonFile = fallback
        }
    }
    
    if (!jsonFile.exists()) {
        println("File quiz.json tidak ditemukan!")
        return
    }
    
    val jsonContent = jsonFile.readText()
    val soalList: List<Soal> = parseJson(jsonContent)
    
    println("Kuis Dimulai!\n")
    
    var skor = 0
    for ((index, soal) in soalList.withIndex()) {
        println("Soal ${index + 1}: ${soal.pertanyaan}")
        soal.opsi.forEachIndexed { i, opsi ->
            println("${i + 1}. $opsi")
        }
        
        print("Jawaban Anda (1-${soal.opsi.size}): ")
        val input = readLine()?.toIntOrNull()
        
        if (input != null && input in 1..soal.opsi.size) {
            if (input - 1 == soal.jawaban_benar) {
                println("Benar!\n")
                skor++
            } else {    
                println("Salah! Jawaban benar: ${soal.opsi[soal.jawaban_benar]}\n")
            }   
        } else {
            println("Input tidak valid!\n")
        }
    }
    
    println("Hasil Akhir")
    println("Skor Anda: $skor/${soalList.size}")
}

fun parseJson(json: String): List<Soal> {
    val soalList: MutableList<Soal> = mutableListOf()
    
    var content = json.trim()
    if (content.startsWith("[")) content = content.substring(1)
    if (content.endsWith("]")) content = content.substring(0, content.length - 1)
    
    val objects: List<String> = content.split("}, {")
    
    for (obj in objects) {
        var cleanObj = obj.trim()
        if (cleanObj.startsWith("{")) cleanObj = cleanObj.substring(1)
        if (cleanObj.endsWith("}")) cleanObj = cleanObj.substring(0, cleanObj.length - 1)
        
        val id: Int = extractInt(cleanObj, "\"id\"")
        val pertanyaan: String? = extractString(cleanObj, "\"pertanyaan\"")
        val opsi: List<String> = extractArray(cleanObj, "\"opsi\"")
        val jawaban_benar: Int = extractInt(cleanObj, "\"jawaban_benar\"")
        
        if (pertanyaan != null && opsi.isNotEmpty()) {
            soalList.add(Soal(id, pertanyaan, opsi, jawaban_benar))
        }
    }
    
    return soalList
}

fun extractString(obj: String, key: String): String? {
    val pattern = Regex("$key\\s*:\\s*\"([^\"]*?)\"")
    return pattern.find(obj)?.groupValues?.get(1)
}

fun extractInt(obj: String, key: String): Int {
    val pattern = Regex("$key\\s*:\\s*(\\d+)")
    return pattern.find(obj)?.groupValues?.get(1)?.toInt() ?: 0
}

fun extractArray(obj: String, key: String): List<String> {
    val pattern = Regex("$key\\s*:\\s*\\[([^\\]]*)]")
    val match = pattern.find(obj) ?: return emptyList<String>()
    
    val result: MutableList<String> = mutableListOf()
    val items: List<String> = match.groupValues[1].split(",")
    
    for (item in items) {
        val cleaned = item.trim().removeSurrounding("\"")
        if (cleaned.isNotEmpty()) {
            result.add(cleaned)
        }
    }
    
    return result
}