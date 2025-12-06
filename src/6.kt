import java.io.File

fun main() {
    val transposedTasks = File("input6.txt").readLines().map { it.split("\\s+".toRegex())}
    val nTasks = transposedTasks[0].size
    val taskSize = transposedTasks.size - 1
    val tasks = (0 until nTasks).map {task -> (0 until taskSize).map { transposedTasks[it][task].toLong() } to opToFunc(transposedTasks[taskSize][task][0]) }
    println(A(tasks))
    println(B())
}

private val opToFunc = { op: Char -> if (op == '*') {a:Long, b:Long -> a*b} else {{a:Long, b:Long -> a+b}} }

private val A = { tasks: List<Pair<List<Long>, (Long, Long) -> Long>> ->
    tasks.sumOf { task -> task.first.reduce(task.second) }
}

fun B (): Long{
    val lines = File("input6.txt").readLines()
    val taskSize = lines.size - 1
    val operations = lines.last().withIndex().filter {(_, char) -> char!=' '}.toList() + IndexedValue(lines[0].length + 1, ' ')
    val operationsWithEnd = operations.zipWithNext().map { (operation, next) -> Triple(operation.value, operation.index, next.index) }
    return operationsWithEnd.sumOf { (operation,  start, end) ->
        val nums = (start until end - 1).map { col ->
            (0 until taskSize).map { row ->
                lines[row][col]
            }.joinToString("").replace(" ", "").toLong()
        }
        nums.reduce (opToFunc(operation))
    }
}
