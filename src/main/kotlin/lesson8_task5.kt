package org.example.lesson_8

fun main() {
    println("Введи кол-во ингредиентов: ")
    val arrayIngredients = readln().toInt()

    val array: Array<String> = Array(arrayIngredients) { "" }

    for (i in 0 until array.size) {
        println("Введи ингредиент ${i + 1}: ")
        array[i] = readln()
    }

    println("Полученные ингредиенты: ${array.joinToString(", ")}")
}