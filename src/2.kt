import java.io.File
import kotlin.math.ceil
import kotlin.math.min
import kotlin.math.sqrt

fun main() {
    val ranges = File("input2.txt").readText().split(",").map { rangeString ->
        rangeString.split("-").map{ it.toLong() }
    }
    println(A(ranges))
    println(B(ranges))
}

fun A(ranges: List<List<Long>>): Long {
    val max = ranges.maxOf { it.max() }
    val maxIt = ceil( sqrt(max.toDouble())).toInt()
    return (1L..maxIt).map{ n ->
        val stringRep = n.toString()
        (stringRep + stringRep).toLong()
    }.filter { n ->
        ranges.any { range -> n >= range[0] && n <= range[1] }
    }.sum()
}
fun B(ranges: List<List<Long>>): Long {
    val max = ranges.maxOf { it.max() }
    val maxIt = ceil( sqrt(max.toDouble())).toInt()
    val maxItLength = max.toString().length
    return (1L..maxIt).map{ n ->
        val stringRep = n.toString()
        val nReps = maxItLength / stringRep.length
        (2..nReps).map{stringRep.repeat(it).toLong()}
    }.flatMap { ns ->
        ns.filter { n -> ranges.any{ range -> n >= range[0] && n <= range[1] }}
    }.toSet().sum()
}
}
