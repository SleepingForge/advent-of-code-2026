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

    // Debug Output
    // val cursorSpaces = step % path.size
    // repeat(cursorSpaces) {
    //     print(" ")
    // }
    // print("^")
    // println("step: $step")
    // println("")

    if (waypoint == path.getCircularIndex(step)) {
        currentWaypointIndex++
    }

    step++
}
step--

println(step)
