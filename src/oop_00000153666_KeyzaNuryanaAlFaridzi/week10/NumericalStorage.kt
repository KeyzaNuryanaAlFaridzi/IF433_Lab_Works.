package oop_00000153666_KeyzaNuryanaAlFaridzi.week10

fun <T> getMax(a: T, b: T): T where T : Comparable<T> {
    return if (a > b) a else b
}