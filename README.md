# Moped Service Route Optimizer

## Overview

This project solves a workforce optimization problem for Check's street operations. The system calculates the minimum time required for a team of specialized workers (Swapper, Fixer, and Mechanic) to complete a predetermined route of moped maintenance tasks.

## Example Routes

### Example 1: Basic Route
```
Input: mopeds = ["S", "F", "SF", "FF"], distance = [2, 4, 3]
Output: 37 minutes
```

**Timeline Breakdown:**
- **Swapper**: 2min travel + 1min work + 6min travel + 1min work = 8min total
- **Fixer**: 6min travel + 5min work + 4min travel + 5min work + 3min travel + 10min work = 29min total  
- **Mechanic**: No tasks = 0min total
- **Total Route Time**: 8 + 29 + 0 = **37 minutes**

## Task Specifications

| Worker Type | Task Symbol | Time per Task | Description |
|-------------|-------------|---------------|-------------|
| Swapper     | S           | 1 minute      | Battery replacement |
| Fixer       | F           | 5 minutes     | Small repairs |
| Mechanic    | M           | 8 minutes     | Major repairs |

## Key Rules

1. **Sequential Route**: All workers must follow mopeds in the given order
2. **Parallel Execution**: Workers can work simultaneously on different mopeds
3. **Task Filtering**: Workers only stop at mopeds that have their specific tasks
4. **Early Termination**: Workers stop when no more tasks remain for them
5. **Travel Time**: Distance array represents travel time between consecutive mopeds
6. **Total Time**: The maximum time among all three workers determines the route completion time

## Technology Stack

- **Language**: Kotlin
- **Build Tool**: Gradle
- **Testing**: JUnit (assumed)
- **IDE**: IntelliJ IDEA

## Getting Started

```bash
# Build the project
./gradlew build

# Run tests
./gradlew test

# Run the application
./gradlew run
```

## Project Structure

```
Case/
├── src/
│   ├── main/kotlin/
│   └── test/kotlin/
├── build.gradle.kts
├── settings.gradle.kts
├── CASE.md
└── README.md
```
