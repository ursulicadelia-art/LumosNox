package com.example.lumosnox

enum class VoiceCommand { LUMOS, NOX }

object VoiceCommandParser {

    // The words plus common misrecognitions
    private val LUMOS_WORDS = setOf("lumos", "lumoș", "lumus", "lumoss", "lumoz")
    private val NOX_WORDS =
        setOf("nox", "knox", "nocs", "nocks", "knocks", "nochs", "noks", "nokes", "naks")

    private val NON_LETTERS = Regex("[^\\p{L}]+")

    /** [transcripts] are ordered best first. */
    fun parse(transcripts: List<String>): VoiceCommand? =
        transcripts.firstNotNullOfOrNull(::lastSpokenCommand)

    // A transcript grows while the user talks ("lumos ... nox"), so the latest word wins
    private fun lastSpokenCommand(transcript: String): VoiceCommand? {
        val words = transcript.lowercase().split(NON_LETTERS).filter { it.isNotEmpty() }
        for (i in words.indices.reversed()) {
            // The recognizer sometimes splits a word in two, e.g. "no x"
            val joined = if (i > 0) words[i - 1] + words[i] else ""
            for (candidate in listOf(words[i], joined)) {
                if (candidate in LUMOS_WORDS) return VoiceCommand.LUMOS
                if (candidate in NOX_WORDS) return VoiceCommand.NOX
            }
        }
        return null
    }
}
