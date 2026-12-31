package com.example.lumosnox

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class VoiceCommandParserTest {

    private fun parse(vararg transcripts: String) = VoiceCommandParser.parse(transcripts.toList())

    @Test
    fun latestSpokenCommandWins() {
        assertEquals(VoiceCommand.NOX, parse("Lumos nox"))
        assertEquals(VoiceCommand.LUMOS, parse("nox, Lumos!"))
    }

    @Test
    fun matchesWordSplitByRecognizer() {
        assertEquals(VoiceCommand.NOX, parse("No X."))
    }

    @Test
    fun ignoresKeywordInsideAnotherWord() {
        assertNull(parse("equinox"))
        assertNull(parse("gun oxide"))
    }

    @Test
    fun bestTranscriptHasPriorityOverAlternatives() {
        assertEquals(VoiceCommand.NOX, parse("knox", "lumos"))
        assertEquals(VoiceCommand.LUMOS, parse("hello", "lumos"))
    }
}
