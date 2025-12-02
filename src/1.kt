import java.io.File
import kotlin.math.absoluteValue

fun main() {
    val rotations = File("input1.txt").readLines().map { line ->
        val dir = line[0]
        val num = line.drop(1).toInt()
        if (dir == 'L') -num else num
    }
    println(A(rotations))
    println(B(rotations))
}

fun A(rotations: List<Int>): Int {
    val positions = rotations.scan(50) { pos, rotation -> (pos + rotation) % 100 }
    return positions.count { it == 0 }
}

fun B(rotations: List<Int>): Int {
    val positions = rotations.fold((50 to 0)) { (pos, zeros), rotation ->
        val newPos = pos + rotation
        val wasZero = pos == 0
        val hitZero = newPos == 0
        val zerosHit = if (newPos < 0) ((newPos.div(100).absoluteValue) + if (wasZero) 0 else 1) else
            newPos.div(100) + if (hitZero) 1 else 0
        newPos.mod(100) to zeros + zerosHit
    }
    return positions.second
}
