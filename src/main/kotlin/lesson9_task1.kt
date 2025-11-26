package org.example.lesson_9

fun main() {

    val ingredients = mutableListOf("булочка", "томат", "лук", "котлета", "кетчуп")

    println("В рецепте есть следующие ингредиенты:")
    ingredients.forEach { ingredient ->
        println(ingredient)
    }
}