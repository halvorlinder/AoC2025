import java.io.File
import kotlin.math.max

fun main() {
    val ranges = File("input3.txt").readLines().map { it.toList().map { it.digitToInt().toLong() } }
    println(A(ranges))
    println(B(ranges))
}

val combineDigits = { d1: Long, d2: Long -> (d1.toString() + d2.toString()).toLong() }

fun A(banks: List<List<Long>>): Long {
    return banks.sumOf { bank ->
        val (index, value) = bank.withIndex().maxBy { it.value }
        if (index == bank.size - 1) combineDigits(bank.dropLast(1).max(), value)
        else combineDigits(value, bank.drop(index+1).max())
    }
}

fun B(banks: List<List<Long>>): Long {
    return banks.sumOf { bank ->
        val bestMatrix = List(13) { MutableList(bank.size + 1) { 0L } }
        for (spent in 1..12) {
            for (upTo in 0 until bank.size) {
                bestMatrix[spent][upTo + 1] = max(
                    combineDigits(bestMatrix[spent - 1][upTo], bank[upTo]),
                    bestMatrix[spent][upTo])
            }
        }
        bestMatrix[12].max()
    }
}
