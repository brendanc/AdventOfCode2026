package util

import java.io.File

const val INPUT_DIR = "src/resources/"
class InputReader(val task: String, val part: String) {

    fun readSampleInput() : String
    {
        return readInput("sample.")
    }

    fun readInput(prefix:String = ""): String {
        var partFileName = ""

        if(prefix.isEmpty())
            partFileName = "part$part.txt"
        else
            partFileName = "$prefix.part$part.txt"

        // 5. Construct the final filename
        val finalFileName = "$task/$partFileName"

        // 6. Read the input
        return readToString(finalFileName)
    }

    fun readToString(fileName: String): String {
        val fullFileName = INPUT_DIR + fileName
        return File(fullFileName).readText()
    }
}