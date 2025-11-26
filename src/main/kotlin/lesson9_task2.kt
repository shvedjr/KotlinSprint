package org.example.lesson9

fun main() {

    val ingredients = mutableListOf("булочка", "котлета", "помидор")

    println("В рецепте есть базовые ингредиенты:\n$ingredients")

    println("Желаете добавить ещё?")
    val answer = readln()
    val isYes = answer.equals("yes", ignoreCase = true)
    if (isYes) {
        println("Какой ингредиент вы хотите добавить?")
        val newIngredient = readln()
        ingredients.add(newIngredient)
    }
    println("Теперь в рецепте есть следующие ингредиенты:\n$ingredients")
}

