package dev.vanderblom.aoc.y2026

import dev.vanderblom.aoc.AbstractDay
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Order
import org.junit.jupiter.api.Test

class Day02 : AbstractDay() {

    @Test
    @Order(1)
    fun `part one - obbvb`() {
        assertThat(partOne("obbvb"))
            .isEqualTo(16)
    }

    @Test
    @Order(1)
    fun `part one - vbgyor`() {
        assertThat(partOne("vbgyor"))
            .isEqualTo(30)
    }

    @Test
    @Order(1)
    fun `part one - roygbv`() {
        assertThat(partOne("roygbv"))
            .isEqualTo(11)
    }

    @Test
    @Order(1)
    fun `part one - vvvvvv`() {
        assertThat(partOne("vvvvvv"))
            .isEqualTo(35)
    }

    @Test
    @Order(2)
    fun `part one - actual`() {
        assertThat(partOne(actualInput.first()))
            .isEqualTo(3716)
    }

    @Test
    @Order(3)
    fun `part two - example`() {
        assertThat(partTwo(exampleInput.first()))
            .isEqualTo(1)
    }

    @Test
    @Order(4)
    fun `part two - actual`() {
        assertThat(partTwo(actualInput.first()))
            .isEqualTo(1)
    }

    companion object {
        const val PATTERN: String = "roygbv"
    }

    private fun partOne(program: String): Int {
        var currPatternIndex = 0;
        return program.toCharArray()
            .fold(0) { acc, nextWaypoint ->

                val steps = (PATTERN + PATTERN).indexOf(nextWaypoint, currPatternIndex+1) - currPatternIndex
                val newIndex = (currPatternIndex + steps) % PATTERN.length
                val newAcc = acc + steps

                println("at ${PATTERN[currPatternIndex]}, $steps steps to $nextWaypoint, newIndex = $newIndex")

                currPatternIndex = newIndex
                newAcc
            }
    }

    private fun partTwo(program: String): Int {
        return 1
    }
}