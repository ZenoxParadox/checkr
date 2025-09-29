package check.routr

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.time.Duration.Companion.minutes

class RouteCalculatorTest {
    private val calculator = RouteCalculator()

    /**
     * Convenience method for mapping to list of stops.
     */
    private val List<String>.toStops: List<List<Task>>
        get() =
            map { apiCode ->
                apiCode.map { Task.from(it) }
            }

    @Test
    fun `test case 1`() {
        val stops = listOf("S", "F", "SF", "FF").toStops
        val distances = listOf(2.minutes, 4.minutes, 3.minutes)

        val result = calculator.calculateTime(stops, distances)

        assertEquals(37.minutes, result)
    }

    @Test
    fun `test case 2`() {
        val stops = listOf("MMM", "SMF", "FMS").toStops
        val distances = listOf(3.minutes, 10.minutes)

        val result = calculator.calculateTime(stops, distances)

        assertEquals(91.minutes, result)
    }

    @Test
    fun `test case 3`() {
        val stops = listOf("MS", "SFF", "MS", "S", "FM", "MMMM", "FF").toStops
        val distances = listOf(4.minutes, 17.minutes, 3.minutes, 6.minutes, 9.minutes, 11.minutes)

        val result = calculator.calculateTime(stops, distances)

        assertEquals(198.minutes, result)
    }

    @Test
    fun `list of distances should be size of mopeds, minus one`() {
        assertThrows<IllegalArgumentException> {
            val stops = listOf("MS", "SFF", "MS", "S", "FM", "MMMM", "FF").toStops
            val distances = listOf(4.minutes, 17.minutes, 3.minutes)

            calculator.calculateTime(stops, distances)
        }
    }

    @Test
    fun `calculateWorkerTime for test case 1 should return correct individual times`() {
        val stops = listOf("S", "F", "SF", "FF").toStops
        val distances = listOf(2.minutes, 4.minutes, 3.minutes)

        // Verify SWAPPER time
        val swapperTime = calculator.calculateWorkerTime(stops, distances, Worker.SWAPPER)
        assertEquals(8.minutes, swapperTime, "Swapper time should be 8 minutes")

        // Verify FIXER time
        val fixerTime = calculator.calculateWorkerTime(stops, distances, Worker.FIXER)
        assertEquals(29.minutes, fixerTime, "Fixer time should be 29 minutes")

        // Verify MECHANIC time
        val mechanicTime = calculator.calculateWorkerTime(stops, distances, Worker.MECHANIC)
        assertEquals(0.minutes, mechanicTime, "Mechanic time should be 0 minutes")
    }

    @Test
    fun `only the swapper would need to work`() {
        val stops = listOf("S", "S").toStops
        val distances = listOf(1.minutes)

        val result = calculator.calculateTime(stops, distances)

        assertEquals(3.minutes, result)
    }

    @Test
    fun `only the swapper would need to work but more`() {
        val stops = listOf("S", "S", "S", "S", "S", "S").toStops
        val distances = listOf(1.minutes, 3.minutes, 5.minutes, 1.minutes, 10.minutes)

        val result = calculator.calculateTime(stops, distances)

        assertEquals(26.minutes, result)
    }

    @Test
    fun `only the swapper would need to work but more with one additional fix`() {
        val stops = listOf("S", "F", "S").toStops
        val distances = listOf(3.minutes, 5.minutes)

        val result = calculator.calculateTime(stops, distances)

        assertEquals(18.minutes, result)
    }

    @Test
    fun `list of only mopeds but no work to be done`() {
        val stops = listOf("", "", "").toStops
        val distances = listOf(1.minutes, 1.minutes)

        val result = calculator.calculateTime(stops, distances)

        assertEquals(0.minutes, result)
    }
}
