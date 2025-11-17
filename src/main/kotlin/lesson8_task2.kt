package org.example.lesson8

import javax.swing.DefaultListSelectionModel

fun main() {
    val hamburger = arrayOf("булочка", "котлета", "соус", "сыр", "соль", "перец")

    while (true) {
        println("Введи ингредиент:")
        val ingredient = readln()

        for (item in hamburger) {
            if (ingredient == item) {
                println("Ингредиент \"$ingredient\" в рецепте есть!")
                return
            }
        }
        println("Такого ингредиента в рецепте нет")
    }
}