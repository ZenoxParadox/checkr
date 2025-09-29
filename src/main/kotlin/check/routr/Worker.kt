package check.routr

enum class Worker(
    val task: Task,
) {
    SWAPPER(Task.SWAP),
    FIXER(Task.SMALL_FIX),
    MECHANIC(Task.BIG_REPAIR),
}
