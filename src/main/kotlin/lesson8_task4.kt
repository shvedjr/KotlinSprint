package org.example.lesson_8

fun main() {
    var hamburger: Array<String> = arrayOf("булочка", "котлета", "соус", "сыр", "соль", "перец")

    for (i in hamburger) {
        println("Ингредиент ${hamburger.indexOf(i) + 1}: $i")
    }

    println("Введите ингредиент для замены:")
    val changeIngredient = readln()

    if (changeIngredient in hamburger) {

        val index = hamburger.indexOf(changeIngredient)

        println("Введите новый ингредиент:")
        val newIngredient = readln()

        hamburger[index] = newIngredient

        println("\nГотово! Вы сохранили следующий список:")
        for (i in hamburger) {
            println("Ингредиент ${hamburger.indexOf(i) + 1}: $i")
        }
    } else {
        println("Ингредиент '$changeIngredient' не найден в списке.")
    }
}