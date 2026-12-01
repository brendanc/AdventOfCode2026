package tasks

import util.InputReader

class Task1 : BaseTask(1) {
    override fun part1() {
        val input = InputReader("task1", "1").readInput()

        val result = getTopOrBottomResuts(input,"top")

        println(result)
    }

    override fun part2() {
        val input = InputReader("task1", "2").readInput()

        val result = getTopOrBottomResuts(input,"bottom")

        println(result)
    }

    fun getTopOrBottomResuts(input:String, order: String) : Int
    {
        val ids = input.split("\n").map { it.toInt() }

        // basically a sql group by w/ counts
        val frequencyMap = ids.groupingBy { it }.eachCount()

        // create empty list to store the sorted results
        var sortedMap: List<Map.Entry<Int, Int>> = mutableListOf<Map.Entry<Int, Int>>()

        // sort by count based on top or bottom
        if(order == "top")
        {
            sortedMap = frequencyMap.entries.sortedByDescending { it.value }
        }
        else
        {
            sortedMap = frequencyMap.entries.sortedBy { it.value }
        }

        // do maths on top 3
        val result = sortedMap[0].key * sortedMap[1].key * sortedMap[2].key

        return result
    }
}