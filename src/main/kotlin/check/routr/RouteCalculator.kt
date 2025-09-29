package check.routr

import kotlin.time.Duration

/**
 * Calculates total route times for different workers based on tasks at various locations.
 */
class RouteCalculator {
    /**
     * Calculates the total time for all workers to complete their tasks along a route.
     * This is the sum of the individual times for each worker type.
     *
     * @param stops A list of stops, where each stop is a list of tasks.
     * @param distances A list of distances between consecutive moped locations.
     * @return The total duration for all workers, which is the sum of each worker's individual route time.
     */
    fun calculateTime(
        stops: List<List<Task>>,
        distances: List<Duration>,
    ): Duration {
        require(stops.size == distances.size + 1) {
            "There must be one more moped stop then there are distances between them."
        }

        return Worker.entries.fold(Duration.ZERO) { acc, worker ->
            acc + calculateWorkerTime(stops, distances, worker)
        }
    }

    /**
     * Calculates the total time for a single worker type to complete all their tasks along a route.
     * The time includes travel to each location with a relevant task and the time to perform the tasks.
     * A worker only travels as far as their last required stop.
     *
     * @param stops A list of stops, where each stop is a list of tasks.
     * @param distances A list of distances between locations.
     * @param worker The type of worker for whom to calculate the time.
     * @return The total duration for the specified worker.
     */
    fun calculateWorkerTime(
        stops: List<List<Task>>,
        distances: List<Duration>,
        worker: Worker,
    ): Duration {
        // Find the last moped where this worker has tasks
        val lastRelevantStop =
            stops.indexOfLast { stop ->
                stop.contains(worker.task)
            }

        if (lastRelevantStop == -1) {
            return Duration.ZERO
        }

        // Travel through the route up to the last relevant moped, summing travel and task times.
        return (0..lastRelevantStop).fold(Duration.ZERO) { total, i ->
            val travelTime = if (i > 0) distances[i - 1] else Duration.ZERO
            val taskCount = stops[i].count { it == worker.task }
            val duration = worker.task.duration * taskCount

            total + travelTime + duration
        }
    }
}
