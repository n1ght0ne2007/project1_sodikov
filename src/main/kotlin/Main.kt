import java.util.*
fun main(args: Array<String>) {
    while (true){
        println("0 Выход")
        println("1 Задача")
        println("2 Задача")
        println("3 Задача")
        println("4 Задача")
        println("5 Задача")
        println("6 Задача")
        print("Выберите пункт меню: ")

        val input= readln()

        when(input){
            "0" -> return
            "1" -> task1()
            "2" -> task2()
            "3" -> task3()
            "4" -> task4()
            "5" -> task5()
            "6" -> task6()
        }
    }
}



fun task1() {
        val scanner = Scanner(System.`in`)
        print("Введите строку: ")
        val input = scanner.nextLine()
        val result = StringBuilder()
        var count = 1
        for (i in 1..input.length) {
            if (i < input.length && input[i] == input[i - 1]) {
                count++
            } else {
                result.append(input[i - 1])
                if (count > 1) {
                    result.append(count)
                }
                count = 1
            }
        }
        println("Результат: $result")
    }
fun task2(){
    print("Введите строку: ")
    val input = readLine() ?: ""

    val counter = sortedMapOf<Char, Int>()

    for (c in input) {
        counter[c] = counter.getOrDefault(c, 0) + 1
    }

    for ((char, count) in counter) {
        println("$char - $count")}
}
fun task3(){
    print("Введите натуральное число: ")
    val input = readLine() ?: return

    try {
        val number = input.toInt()
        if (number <= 0) {
            println("Введите положительное число!")
        } else {
            val binary = Integer.toBinaryString(number)
            println("Двоичное представление: $binary")
        }
    } catch (e: NumberFormatException) {
        println("Ошибка: введите корректное число.")
    }
}
fun task4(){
    print("Введите первое число: ")
    val num1 = readLine()?.toDoubleOrNull()
    if (num1 == null) {
        println("Ошибка: некорректное число!")
        return
    }

    print("Введите второе число: ")
    val num2 = readLine()?.toDoubleOrNull()
    if (num2 == null) {
        println("Ошибка: некорректное число!")
        return
    }

    print("Введите операцию (+ - * /): ")
    val op = readLine()

    val result = when (op) {
        "+" -> num1 + num2
        "-" -> num1 - num2
        "*" -> num1 * num2
        "/" -> {
            if (num2 == 0.0) {
                println("Ошибка: деление на ноль!")
                return
            } else {
                num1 / num2
            }
        }
        else -> {
            println("Ошибка: неизвестная операция '$op'")
            return
        }
    }

    println("Результат: $result")
}
fun task5(){
    print("Введите число n: ")
    val n = readLine()?.toLongOrNull()
    if (n == null || n <= 0) {
        println("Ошибка: введите положительное число n!")
        return
    }

    print("Введите основание степени x: ")
    val x = readLine()?.toLongOrNull()
    if (x == null || x <= 1) {
        println("Ошибка: основание x должно быть больше 1!")
        return
    }

    var y = 0
    var power: Long = 1
    while (power < n) {
        power *= x
        y++
    }

    if (power == n) {
        println("Целочисленный показатель степени: y = $y")
    } else {
        println("Целочисленный показатель не существует")
    }

}
fun task6(){

        print("Введите первую цифру: ")
        val a = readLine()?.toIntOrNull()
        if (a == null || a !in 0..9) {
            println("Ошибка: введите одну цифру (0-9)!")
            return
        }

        print("Введите вторую цифру: ")
        val b = readLine()?.toIntOrNull()
        if (b == null || b !in 0..9) {
            println("Ошибка: введите одну цифру (0-9)!")
            return
        }

        if (a == b) {
            println("Ошибка: цифры должны быть различными!")
            return
        }

        val results = mutableListOf<Int>()
        if (b % 2 == 1) results.add(a * 10 + b) // число, где b стоит на конце
        if (a % 2 == 1) results.add(b * 10 + a) // число, где a стоит на конце

        if (results.isEmpty()) {
            println("Создать нечетное число невозможно")
        } else {
            println("Возможные нечётные числа: ${results.joinToString(", ")}")
        }

}