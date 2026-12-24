package dev.vanderblom.aoc.y2026

import dev.vanderblom.aoc.AbstractDay
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Order
import org.junit.jupiter.api.Test

class Day01 : AbstractDay() {

    @Test
    @Order(1)
    fun `part one - example`() {
        assertThat(partOne(exampleInput))
            .isEqualTo(186276)
    }

    @Test
    @Order(2)
    fun `part one - actual`() {
        assertThat(partOne(actualInput))
            .isEqualTo(273992372)
    }

    @Test
    @Order(3)
    fun `part two - example`() {
        assertThat(partTwo(exampleInput))
            .isEqualTo(193050)
    }

    @Test
    @Order(4)
    fun `part two - actual`() {
        assertThat(partTwo(actualInput))
            .isEqualTo(100606968)
    }

    private fun partOne(input: List<String>): Int {
        return countValues(input)
            .sortedByDescending { [_, size] -> size }
            .productOfTop(3)
    }

    private fun partTwo(input: List<String>): Int {
        return countValues(input)
            .sortedBy { [_, size] -> size }
            .productOfTop(3)
    }

    private fun List<Pair<Int, Int>>.productOfTop(n: Int): Int {
        return this.take(n)
            .map { [id, _] -> id }
            .reduce { a, b -> a * b }
    }

    private fun countValues(input: List<String>): List<Pair<Int, Int>> = input
        .groupBy { it.toInt() }
        .mapValues { it.value.size }
        .toList()
}