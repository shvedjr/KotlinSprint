package org.example.lesson_8

fun main() {
    val hamburger = arrayOf("булочка", "котлета", "соус", "сыр", "соль", "перец")

    while (true) {
        println("Введи ингредиент:")
        val ingredient = readln()

        if (ingredient in hamburger) {
            println("Ингредиент \"$ingredient\" в рецепте есть!")
            return
        }
        println("Такого ингредиента в рецепте нет")
    }
}