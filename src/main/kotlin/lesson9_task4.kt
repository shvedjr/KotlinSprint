package org.example.lesson_9

fun main() {

    println("Введи 5 ингредиентов блюда через запятую:")
    val userIngredients = readln()

    val ingredients = userIngredients.split(", ").map { it.trim() }

    if (ingredients.size != 5) {
        println("Ошибка: нужно ввести ровно 5 ингредиентов")
        return
    }
    val newIngredients = ingredients.sorted()
    println ("Отсортированный список ингредиентов:")
    newIngredients.forEach { println(it)}


}