import java.io.File

fun main() {
    val lines = File("input7.txt").readLines()
    val start = lines.first().indexOf("S")
    println(A(start, lines))
    println(B(start, lines))
}

private val A = { start: Int, lines: List<String> ->
    val splitters = lines.map { line -> line.withIndex().filter { (_, char) -> char == '^' }.map { it.index }.toSet() }
    splitters.fold(hashSetOf(start) to 0) { (cols, split), splitters ->
        val (hits, misses) = cols.partition { it in splitters }
        val newCols = hits.flatMap { col -> listOf(col - 1, col + 1) }.toSet()
        newCols.union(misses).toHashSet() to split + hits.size
    }.second
}

private val B = { start: Int, lines: List<String> ->
    val possibilities = Array(lines.size) { LongArray(lines[0].length) { 1L } }
    lines.withIndex().reversed().drop(1).forEach { (row, newLine) ->
        newLine.forEachIndexed { col, char ->
            possibilities[row][col] = if (char == '^') possibilities[row + 1][col - 1] + possibilities[row + 1][col + 1]
            else possibilities[row + 1][col]
        }
    }
    possibilities[0][start]
}
