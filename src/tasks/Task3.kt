package tasks

import util.InputReader

class Task3 : BaseTask(3) {
    override fun part1() {
        val input = InputReader("task3","1").readInput()
        val grid = Task3Grid(input)
        grid.init()
        println(grid.countRegularSquares())

    }

    override fun part2() {
        val input = InputReader("task3","2").readInput()
        val grid = Task3Grid(input)
        grid.init()
        println(grid.countRotatedSquares())
    }
}

class Task3Grid(val input: String)
{
    var points = ArrayList<Task3GridPoint>()

    fun init() {
        val rows = input.lines()
        var y = 0
        rows.forEach { row ->
            var x = 0
            row.forEach { column ->
                // only consider # values
                if(column == '#') {
                    points.add(Task3GridPoint(x, y, column.toString()))
                }
                x++
            }
            y++

        }
        println("points: $points")
    }

    fun countRotatedSquares() : Int {
        var count = 0

        points.forEach { tl ->
            // find all points "to the right"
            val pointsToTheRight = points.filter { it.x > tl.x && it.y >= tl.y}

            pointsToTheRight.forEach{ tr ->
                val xdiff = tr.x - tl.x
                val ydiff = tr.y - tl.y

                val bl = points.firstOrNull() { it.x == tl.x - ydiff  && it.y == tl.y + xdiff  }
                val br =  points.firstOrNull() { it.x == tr.x - ydiff  && it.y == tr.y + xdiff  }


                if(bl != null && br != null)
                {
                    count++
                    println("Square: $tl $tr $bl $br")
                }
            }
        }

        return count
    }

    fun countRegularSquares() : Int {
        var count = 0
        points.forEach { tl ->
            // find all points on the same row and see if they make a square
            val pointsOnSameRow = points.filter { it.y == tl.y && it.x > tl.x}
            pointsOnSameRow.forEach {tr ->
                val xdiff = tr.x - tl.x

                val bl = points.firstOrNull() { it.x == tl.x && it.y == tl.y+xdiff}
                val br = points.firstOrNull() { it.x == tr.x  && it.y == tr.y + xdiff}

                if(bl != null && br != null)
                {
                    count++
                    println("Square: $tl $tr $bl $br")
                }
            }
        }

        return count
    }

}

class Task3GridPoint(val x: Int, val y: Int, val value: String)
{
    override fun toString(): String {
        return "X=$x,Y=$y,Value=$value"
    }
}