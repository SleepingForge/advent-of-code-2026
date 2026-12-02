#!/usr/bin/env kotlin

import java.io.File

val input = File("./input").readText().toCharArray()
val path = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv".toCharArray()

fun CharArray.getCircularIndex(index: Int): Char {
    return this[index % this.size]
}

var step = 0
var currentWaypointIndex = 0

while (currentWaypointIndex < input.size) {
    val waypoint = input[currentWaypointIndex]

    if (waypoint == path.getCircularIndex(step)) {
        currentWaypointIndex++
    }

    step++
}
step--

println(step)
