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
        """
    )
    println("\nСколько порций вы хотите приготовить?")
    val portions = readln().toInt()

    val totalLavash = ingredients[0] * portions
    val totalChicken = ingredients[1] * portions
    val totalCabbage = ingredients[2] * portions
    val totalTomatoes = ingredients[3] * portions
    val totalMayonnaise = ingredients[4] * portions

    println(
        """
            |На $portions порций Вам понадобится:
         |Лаваш - ${totalLavash}шт.
         |Курица - ${totalChicken}гр.
         |Капуста - ${totalCabbage}гр.
         |Помидоры - ${totalTomatoes}гр.
         |Майонез - ${totalMayonnaise}гр.
         """.trimMargin()
    )

}