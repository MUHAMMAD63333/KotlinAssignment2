// Assignment 2 - KotlinAssignment2
// Author: Muhammad Kamran Aslam

// A) Encrypt a string by shifting letters FORWARD by "key" positions
fun encryptShiftForward(input: String, key: Int): String {
    // keep key within 0-25 range
    val shift = ((key % 26) + 26) % 26

    val result = StringBuilder()

    for (ch in input) {
        when {
            ch in 'a'..'z' -> {
                val base = 'a'.code
                val offset = ch.code - base
                val newChar = ((offset + shift) % 26 + base).toChar()
                result.append(newChar)
            }
            ch in 'A'..'Z' -> {
                val base = 'A'.code
                val offset = ch.code - base
                val newChar = ((offset + shift) % 26 + base).toChar()
                result.append(newChar)
            }
            else -> {
                // keep spaces, digits, punctuation unchanged
                result.append(ch)
            }
        }
    }

    return result.toString()
}

// B) Check if two single words are anagrams of each other
fun areAnagrams(word1: String, word2: String): Boolean {
    val w1 = word1.lowercase().toCharArray().sorted()
    val w2 = word2.lowercase().toCharArray().sorted()
    return w1 == w2
}

// C) Check if "needle" is a substring of "haystack" WITHOUT using String.contains
fun isSubstring(haystack: String, needle: String): Boolean {
    if (needle.isEmpty()) return true
    if (needle.length > haystack.length) return false

    // manual search
    for (start in 0..(haystack.length - needle.length)) {
        var match = true
        for (i in needle.indices) {
            if (haystack[start + i] != needle[i]) {
                match = false
                break
            }
        }
        if (match) return true
    }
    return false
}

// D) Analyze a string and return the longest word it contains
fun longestWord(input: String): String? {
    // split on everything that is NOT a letter
    val words = input
        .split(Regex("[^A-Za-z]+"))
        .filter { it.isNotEmpty() }

    if (words.isEmpty()) return null

    return words.maxByOrNull { it.length }
}

// A helper for D) to also show character frequencies
fun charFrequencies(input: String): Map<Char, Int> {
    val counts = mutableMapOf<Char, Int>()
    for (ch in input) {
        if (ch != ' ') { // ignore spaces
            counts[ch] = (counts[ch] ?: 0) + 1
        }
    }
    return counts
}

// Simple test harness for all four parts
fun main() {
    println("=== A) Encryption ===")
    val original = "Hello Kotlin"
    val encrypted = encryptShiftForward(original, 3)
    println("Original : $original")
    println("Encrypted: $encrypted")

    println("\n=== B) Anagrams ===")
    println("dusty / study -> ${areAnagrams("dusty", "study")}")
    println("hello / world -> ${areAnagrams("hello", "world")}")

    println("\n=== C) Substring (no contains) ===")
    val s1 = "Kotlin programming is fun"
    val s2 = "program"
    val s3 = "Java"
    println("\"$s2\" in \"$s1\" -> ${isSubstring(s1, s2)}")
    println("\"$s3\" in \"$s1\" -> ${isSubstring(s1, s3)}")

    println("\n=== D) Longest word + char frequencies ===")
    val sentence = "This is a sample sentence for Kotlin string functions."
    val longest = longestWord(sentence)
    println("Sentence: $sentence")
    println("Longest word: $longest")

    val freqs = charFrequencies("banana")
    println("Character frequencies in \"banana\":")
    for ((ch, count) in freqs) {
        println("$ch : $count")
    }
}
