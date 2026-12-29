package dev.vanderblom.aoc.y2026

import dev.vanderblom.aoc.AbstractDay
import dev.vanderblom.aoc.DataGrid
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Order
import org.junit.jupiter.api.Test

class Day03 : AbstractDay() {

    @Test
    @Order(1)
    fun `part one - example`() {
        assertThat(partOne(exampleInput))
            .isEqualTo(30)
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
            .isEqualTo(1)
    }

    @Test
    @Order(4)
    fun `part two - actual`() {
        assertThat(partTwo(actualInput))
            .isEqualTo(1)
    }

    private fun partOne(input: List<String>): Int {
        val grid = DataGrid(input)
        val allTrees = grid.findAll('#')
        val treesByRow = allTrees
            .groupBy { it.row }

        return allTrees
            .filter { (val row, val col) -> col != grid.width - 1 && row != grid.height - 1 }
            .sumOf { topLeft ->
                treesByRow
                    .getValue(topLeft.row)
                    .filter { coord -> coord.col > topLeft.col }
                    .count { topRight ->
                        val size = topRight.col - topLeft.col
                        grid[topLeft.downN(size)] == '#' && grid[topRight.downN(size)] == '#'
                    }
            }
    }

    private fun partTwo(input: List<String>): Int {
        return input.size
    }
}