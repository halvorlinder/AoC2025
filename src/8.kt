import java.io.File

fun main() {
    val coords = File("input8.txt").readLines().map { it.split(",").map { it.toInt() } }
    val distances = coords.flatMapIndexed { i, p ->
        coords.withIndex().drop(i + 1).map { (j, q) -> Triple(i, j, squareDistance(p, q)) }
    }
    val orderedDistances = distances.sortedBy { it.third }
    println(A(orderedDistances, coords.size, 1000))
    println(B(orderedDistances, coords, coords.size))
}

class UnionFind(n: Int) {
    val parent = IntArray(n) { it }
    val rank = IntArray(n) { 0 }

    fun find(x: Int): Int {
        if (parent[x] != x) {
            parent[x] = find(parent[x])
        }
        return parent[x]
    }

    fun union(x: Int, y: Int): Boolean {
        val rootX = find(x)
        val rootY = find(y)
        if (rootX == rootY) return false

        when {
            rank[rootX] < rank[rootY] -> parent[rootX] = rootY
            rank[rootX] > rank[rootY] -> parent[rootY] = rootX
            else -> {
                parent[rootY] = rootX
                rank[rootX]++
            }
        }
        return true
    }

    fun getSets(): Map<Int, List<Int>> {
        return (0..<parent.size).groupBy { find(parent[it]) }
    }
}

val squareDistance = { p: List<Int>, q: List<Int> -> p.zip(q).sumOf { (c1, c2) -> (c1 - c2).toLong().let { it * it } } }

private val A = { distances: List<Triple<Int, Int, Long>>, nBoxes: Int, take: Int ->
    val unionFind = UnionFind(nBoxes)
    val edges = distances.take(take)
    edges.forEach { (i, j, _) -> unionFind.union(i, j) }
    unionFind.getSets().values.map { it.size }.sortedDescending().take(3).fold(1) { acc, size -> acc * size }
}

private val B = { distances: List<Triple<Int, Int, Long>>, coords: List<List<Int>>, nBoxes: Int ->
    val unionFind = UnionFind(nBoxes)
    val taken = distances.filter { (i, j, _) -> unionFind.union(i, j) }
    taken.last().let { (i, j, _) -> coords[i][0].toLong() * coords[j][0].toLong() }
}
