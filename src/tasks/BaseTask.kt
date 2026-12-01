package tasks

abstract class BaseTask(val taskNumber: Int) {
    abstract fun part1()
    abstract fun part2()
    fun part(partNumber: Int) = when(partNumber) {
        1 -> part1()
        2 -> part2()
        else -> throw IllegalArgumentException("Part $partNumber not yet supported")
    }
}