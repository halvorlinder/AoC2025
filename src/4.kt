import java.io.File

fun main() {
    val rollMap = File("input4.txt").readLines().map { it.toList() }
    val rowIndices = 0 until rollMap.size
    val colIndices = 0 until rollMap[0].size
    val iterations =
        generateSequence({ rollMap }, { rolls ->
            var updated = false
            val mapped = rowIndices.map { row ->
                colIndices.map { col ->
                    val update = isRoll(rolls, row, col) && neighborRolls(rolls, row, col) < 4
                    if (update) updated = true
                    if (update) '.' else rolls[row][col]
                }
            }
            if (updated) mapped else null
        })

    println(A(iterations))
    println(B(iterations))
}

val dirs = listOf(-1 to -1, -1 to 0, -1 to 1, 0 to -1, 0 to 1, 1 to -1, 1 to 0, 1 to 1)
val isRoll =
    { rolls: List<List<Char>>, r: Int, c: Int -> r >= 0 && c >= 0 && r < rolls.size && c < rolls[0].size && rolls[r][c] == '@' }
val neighborRolls = { rolls: List<List<Char>>, r: Int, c: Int -> dirs.count { (y, x) -> isRoll(rolls, r + y, x + c) } }
val countRolls = { rolls: List<List<Char>> -> rolls.sumOf { row -> row.count { it == '@' } } }


private val A = { iterations: Sequence<List<List<Char>>> ->
    countRolls(iterations.first()) - countRolls(iterations.drop(1).first())
}

private val B = { iterations: Sequence<List<List<Char>>> ->
    countRolls(iterations.first()) - countRolls(iterations.last())
}
