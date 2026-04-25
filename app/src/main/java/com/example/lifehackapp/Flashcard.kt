package com.example.lifehackapp

/**
 * Represents a single flashcard question.
 *
 * @param statement The life hack or urban myth statement shown to the user.
 * @param isHack    True if the statement is a genuine life hack; false if it is an urban myth.
 * @param explanation A short explanation revealed after the user answers.
 */
data class Flashcard(
    val statement: String,
    val isHack: Boolean,
    val explanation: String
)

/**
 * Central list of flashcard questions used throughout the app.
 * Add or reorder items here to change the quiz content without touching any Activity.
 */
object Questions {
    val list: List<Flashcard> = listOf(
        Flashcard(
            statement = "Placing a wooden spoon across a boiling pot stops it from boiling over.",
            isHack = true,
            explanation = "True hack! The spoon disrupts surface tension and pops bubbles before they overflow."
        ),
        Flashcard(
            statement = "You only use 10% of your brain at any given time.",
            isHack = false,
            explanation = "Urban myth! Brain scans show virtually all areas are active, most of them daily."
        ),
        Flashcard(
            statement = "Rubbing a banana peel on a mosquito bite can reduce itching.",
            isHack = true,
            explanation = "Real hack! The natural oils and sugars in banana peel have a mild soothing effect."
        ),
        Flashcard(
            statement = "Drinking coffee before a 20-minute nap (a 'coffee nap') makes you more alert.",
            isHack = true,
            explanation = "Legit hack! Caffeine takes ~20 min to kick in, so it hits just as you wake — double boost."
        ),
        Flashcard(
            statement = "Eating carrots dramatically improves your night vision.",
            isHack = false,
            explanation = "Urban myth! Carrots support normal vision, but they won't give you super night sight."
        )
    )
}
