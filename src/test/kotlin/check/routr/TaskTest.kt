package check.routr

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class TaskTest {
    @Test
    fun `from should return correct task for each valid code`() {
        assertEquals(Task.SWAP, Task.from('S'))
        assertEquals(Task.SMALL_FIX, Task.from('F'))
        assertEquals(Task.BIG_REPAIR, Task.from('M'))
    }

    @Test
    fun `from should throw IllegalArgumentException for invalid code`() {
        assertThrows<IllegalArgumentException> {
            Task.from('X')
        }
    }
}
