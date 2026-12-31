package dev.vanderblom.aoc.y2026

import dev.vanderblom.aoc.AbstractDay
import dev.vanderblom.aoc.Coord
import dev.vanderblom.aoc.DataGrid
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Order
import org.junit.jupiter.api.Test

private const val TREE = '#'

class Day03 : AbstractDay() {

    @Test
    @Order(1)
    fun `part one - example`() {
        assertThat(partOne(exampleInput))
            .isEqualTo(91)
    }

    @Test
    @Order(2)
    fun `part one - actual`() {
        assertThat(partOne(actualInput))
            .isEqualTo(312)
    }

    @Test
    @Order(3)
    fun `part two - example`() {
        assertThat(partTwo(exampleInput))
            .isEqualTo(196)
    }

    @Test
    @Order(4)
    fun `part two - actual`() {
        assertThat(partTwo(actualInput))
            .isEqualTo(1417)
    }

    private fun partOne(input: List<String>): Int {
        return countSquares(input) { topLeft, topRight ->
            topRight.col > topLeft.col && topRight.row == topLeft.row
        }
    }

    private fun partTwo(input: List<String>): Int {
        return countSquares(input) { topLeft, topRight ->
            topRight.col > topLeft.col && topRight.row >= topLeft.row
        }
    }

    private fun countSquares(input: List<String>, condition: (Coord, Coord) -> Boolean): Int {
        val grid = DataGrid(input)
        val allTrees = grid.findAll(TREE)
        return allTrees
            .filter { (val row, val col): Coord -> col != grid.width - 1 && row != grid.height - 1 }
            .sumOf { topLeft ->
                allTrees
                    .filter { topRight -> condition(topLeft, topRight) }
                    .count { topRight ->
                        val diffX = topRight.col - topLeft.col
                        val diffY = topRight.row - topLeft.row
                        grid[topLeft.downN(diffX).leftN(diffY)] == TREE
                                && grid[topRight.downN(diffX).leftN(diffY)] == TREE
                    }
            }
    }
}