#!/usr/bin/env kotlin

import java.io.File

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
step--

println(step)
println(partOne(input))
