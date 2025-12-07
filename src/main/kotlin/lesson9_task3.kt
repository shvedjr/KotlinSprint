package org.example.lesson_9

fun main() {
    val ingredients = listOf(1, 150, 50, 50, 30)

    println(
        """
            |Кол-во ингредиентов для 1 порции шаурмы:
            |Лаваш: ${ingredients[0]}шт.
            |Курица: ${ingredients[1]}гр.
            |Капуста: ${ingredients[2]}гр.
            |Помидоры: ${ingredients[3]}гр.
            |Майонез: ${ingredients[4]}гр.
        """.trimMargin()
    )
    println("\nСколько порций вы хотите приготовить?")
    val portions = readln().toInt()

    val totalIngredients = ingredients.map { it * portions }

    println(
        """
            |На $portions порций Вам понадобится:
            |Лаваш - ${totalIngredients[0]}шт.
            |Курица - ${totalIngredients[1]}гр.
            |Капуста - ${totalIngredients[2]}гр.
            |Помидоры - ${totalIngredients[3]}гр.
            |Майонез - ${totalIngredients[4]}гр.
        """.trimMargin()
    )
}