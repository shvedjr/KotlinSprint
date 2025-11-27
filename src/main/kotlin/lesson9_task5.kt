package org.example.lesson_9

fun main() {
    val ingredients = mutableSetOf<String>()

    for (i in 1..5) {
        var ingredient: String

        while (true) {
            print("Введите ингредиент $i: ")
            ingredient = readln()

            if (ingredient !in ingredients) {
                ingredients.add(ingredient)
                break
            } else {
                println("Ингредиент '$ingredient' уже был введен! Пожалуйста, введите другой ингредиент.")
            }
        }
    }

    val result = ingredients.sorted().mapIndexed { index, item ->
        if (index == 0) item.replaceFirstChar { it.uppercase() } else item
    }.joinToString(", ")

    println(result)
}