import java.util.PriorityQueue

fun kthLargest(values: IntArray, k: Int): Int {
    require(k in 1..values.size)
    val heap = PriorityQueue<Int>()
    for (x in values) {
        heap.add(x)
        if (heap.size > k) heap.remove()
    }
    return heap.element()
}
private data class Cursor(val row: Int, val pos: Int, val value: Int)
fun mergeSorted(rows: List<IntArray>): List<Int> {
    val heap = PriorityQueue(compareBy(Cursor::value))
    for ((i,row) in rows.withIndex()) if (row.isNotEmpty()) heap.add(Cursor(i,0,row[0]))
    return buildList {
        while (heap.isNotEmpty()) {
            val (row,pos,value) = heap.remove()
            add(value)
            if (pos < rows[row].lastIndex) heap.add(Cursor(row,pos+1,rows[row][pos+1]))
        }
    }
}

fun main() {
    println(kthLargest(intArrayOf(3,2,1,5,6,4),2))
}
