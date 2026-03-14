package profilechecker.model

data class UserProfile(
    val name: String,
    val age: Int?,
    val city: String,
    val status: String
) {
    fun printReport() {
        val report = """
        
                           ПРОФИЛЬ ПОЛЬЗОВАТЕЛЯ
        Имя:     ${if (name.isNotEmpty()) name else "не указано"}
        Возраст: ${age ?: "не указан"}
        Город:   $city
        
        Статус:  $status
        """.trimIndent()

        println(report)
    }
}