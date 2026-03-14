package profilechecker.processor

import profilechecker.model.UserProfile

fun processUserData(rawName: String, rawAge: String?, rawCity: String): UserProfile {
    val processedName = rawName
        .trim()
        .lowercase()
        .replaceFirstChar { it.uppercase() }

    val processedAge = rawAge
        ?.takeIf { it.isNotBlank() }
        ?.toIntOrNull()

    val processedCity = rawCity
        .trim()
        .replace("\\s+".toRegex(), " ")
        .ifEmpty { "не указан" }

    val status = when {
        processedAge == null -> "недостаточно данных"
        processedAge < 18 -> "несовершеннолетний"
        processedAge in 18..60 -> "взрослый пользователь"
        else -> "пожилой пользователь"
    }

    return UserProfile(processedName, processedAge, processedCity, status)
}