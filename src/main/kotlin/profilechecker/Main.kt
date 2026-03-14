package profilechecker

import profilechecker.processor.processUserData

fun main() {
    println("Profile Checker")
    println("Введите данные пользователя:\n")

    print("Имя: ")
    val inputName = readlnOrNull() ?: ""

    print("Возраст: ")
    val inputAge = readlnOrNull()

    print("Город: ")
    val inputCity = readlnOrNull() ?: ""

    val profile = processUserData(inputName, inputAge, inputCity)
    profile.printReport()
}