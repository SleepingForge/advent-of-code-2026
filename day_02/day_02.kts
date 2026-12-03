#!/usr/bin/env kotlin

import java.io.File
import kotlin.to

val input = File("./input").readText().toCharArray()
val path = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv".toCharArray()

fun CharArray.getCircularIndex(index: Int): Char {
    return this[index % this.size]
}

fun partOne(input: CharArray): Int {
    var step = 0
    var currentWaypointIndex = 0

    while (currentWaypointIndex < input.size) {
        step++
        val waypoint = input[currentWaypointIndex]

        if (waypoint == path.getCircularIndex(step)) {
            currentWaypointIndex++
        }
    }
    return step
}

fun partTwo(input: CharArray): CharArray {
    val waypointCountMap: MutableMap<Char, Int> = mutableMapOf('r' to 0, 'v' to 0, 'b' to 0, 'g' to 0, 'y' to 0, 'o' to 0)

    input.forEach { char -> waypointCountMap[char] = waypointCountMap.getOrDefault(char, 0) + 1 }

    val r = "r".repeat(waypointCountMap['r'] ?: 0)
    val v = "v".repeat(waypointCountMap['v'] ?: 0)
    val b = "b".repeat(waypointCountMap['b'] ?: 0)
    val g = "g".repeat(waypointCountMap['g'] ?: 0)
    val y = "y".repeat(waypointCountMap['y'] ?: 0)
    val o = "o".repeat(waypointCountMap['o'] ?: 0)

    return (r + v + b + g + y + o).toCharArray()
}

println(partOne(input))
println(partOne(partTwo(input)))
