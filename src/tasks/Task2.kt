package tasks

import util.InputReader
import kotlin.collections.indexOf
import kotlin.math.abs

class Task2 : BaseTask(2) {

    override fun part1() {
        val program = InputReader("task2", "1").readInput()
        println(calcDistance(program))
    }

    override fun part2() {
        val program =  InputReader("task2", "1").readInput()
        val reversed_pattern = arrayOf("r","v","b","g","y","o")

        var new_input = arrayListOf<String>()

       reversed_pattern.forEach { rv ->
           val f = program.filter { it.toString() == rv }.count()

           for(i in 1..f){
               new_input += rv
           }
       }

        println(new_input.joinToString(""))
        val total = calcDistance(new_input.joinToString(""))
        println(total)
    }

    fun calcDistance(input : String) : Int
    {
        val waypoint_pattern = arrayOf("r","o","y","g","b","v")
        val program_steps  = input.split("").filter { it.isNotEmpty() }

        var total = 0
        var last_index = 0

        for(i in program_steps)
        {
            var x = waypoint_pattern.indexOf(i)
            var distance = x - last_index
            last_index = x
            if(distance == 0) distance = waypoint_pattern.size
            if(distance < 0) distance = waypoint_pattern.size + (distance)
            println("step: $i")
            println("distance: $distance")
            println("last_index: $last_index")

            total += distance
        }

        return total
    }

}