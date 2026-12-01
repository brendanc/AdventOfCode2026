
fun main() {
    val taskArgs = arrayOf("1", "1")
    val task = TaskResolver().resolveTask(taskArgs[0].toInt())
    task.part(taskArgs[1].toInt())

}