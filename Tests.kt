object Tests {
    @JvmStatic
    fun main(args: Array<String>) {
        check(kthLargest(intArrayOf(5,5,1),2) == 5)
        check(mergeSorted(listOf(intArrayOf(1,5),intArrayOf(),intArrayOf(1,2))) == listOf(1,1,2,5))
        println("Tests passed")
    }
}
