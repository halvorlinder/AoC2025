import java.io.File
import kotlin.math.max
import kotlin.math.min

fun main() {
    val parts = File("input5.txt").readText().split("\n\n")
    val ranges = parts[0].split("\n").map { line ->
        val stringRange = line.split("-")
        LongRange(stringRange[0].toLong(), stringRange[1].toLong())
    }
    val ingredients = parts[1].split("\n").map { it.toLong() }
    println(A(ranges, ingredients))
    println(B(ranges))
}

fun A(ranges: List<LongRange>, ingredients: List<Long>): Int {
    return ingredients.count { ingredient -> ranges.any { it.contains(ingredient) } }
}

val mergeRanges = { r1: LongRange, r2: LongRange -> LongRange(min(r1.first, r2.first), max(r1.last, r2.last)) }

val hasOverlap = { r1: LongRange, r2: LongRange ->
    r1.first <= r2.first && r1.last >= r2.first ||
            r1.first <= r2.last && r1.last >= r2.last
            || r2.first <= r1.first && r2.last >= r1.last
}

fun B(ranges: List<LongRange>): Long {
    var remaining = ranges.toMutableList()
    val disjoint = MutableList(0){ LongRange(0L, 0L) }
    while (remaining.isNotEmpty()) {
        val head = remaining[0]
        val (overlapping, nonOverlapping) = remaining.partition { hasOverlap(it, head) }
        remaining = nonOverlapping.toMutableList()
        if (overlapping.size == 1) {
            disjoint.addLast(head)
        }
        else{
            remaining.addLast(overlapping.reduce { acc, longs -> mergeRanges(acc, longs) })
        }
    }
    return disjoint.sumOf { range -> range.last - range.first + 1 }
}

