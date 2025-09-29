package check.routr

import kotlin.time.Duration
import kotlin.time.Duration.Companion.minutes

enum class Task(
    val duration: Duration,
    val apiCode: Char,
) {
    SWAP(1.minutes, 'S'),
    SMALL_FIX(5.minutes, 'F'),
    BIG_REPAIR(8.minutes, 'M'),
    ;

    companion object {
        private val apiCodes = entries.associateBy { it.apiCode }

        fun from(code: Char): Task = apiCodes[code] ?: throw IllegalArgumentException("Unknown task code: $code")
    }
}
