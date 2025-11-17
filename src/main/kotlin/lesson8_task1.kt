package org.example.lesson_8

fun main() {

    val views = arrayOf(120, 92, 132, 210, 75, 543, 150)
    var total = 0

    for (dayViews in views) {
        total += dayViews
    }

    println("Всего просмотров: $total")
}