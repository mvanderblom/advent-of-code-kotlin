package dev.vanderblom.aoc

data class Coord(val row: Int, val col: Int) {
    operator fun plus(coordB: Coord) = Coord(row + coordB.row, col + coordB.col)
    operator fun minus(coordB: Coord) = Coord(row - coordB.row, col - coordB.col)
    operator fun times(i: Int) = Coord(row * i, col * i)

    fun getNeighbours() = listOf(up(), right(), down(), left())

    fun up() = Coord(row - 1, col)
    fun down() = downN(1)
    fun downN(n: Int) = Coord(row  + n, col)
    fun left() = leftN(1)
    fun leftN(n: Int) = Coord(row, col - n)
    fun right() = Coord(row, col + 1)

    fun isWithIn(grid: DataGrid) =
        this.row >= 0 && this.col >= 0
                && this.row < grid.height
                && this.col < grid.width

    fun withIn(grid: Grid) = Coord((row + grid.height) % grid.height, (col + grid.width) % grid.width)

    fun getSurrounding(grid: DataGrid, n: Int = 1, includeSelf: Boolean = true) =
        grid.getSurrounding(this, n, includeSelf)
}

fun Char.toMove() = when (this) {
    '^' -> Coord::up
    '>' -> Coord::right
    'v' -> Coord::down
    '<' -> Coord::left
    else -> throw IllegalArgumentException("unkown move $this")
}
