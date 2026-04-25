Life Hack or Urban Myth?
A native Android flashcard quiz app built with Kotlin in Android Studio for the IMAD5112 module.

Purpose
The internet is full of life hacks and urban myths that look equally convincing. This app challenges users to tell them apart through a fast, fun flashcard game. Each round presents 5 statements — the player taps Hack or Myth, gets instant feedback, and earns a personalised score at the end.

Screens
Screen	Description
Welcome	App description and a Start button to begin the quiz
Question	Displays a flashcard statement with Hack / Myth answer buttons and feedback
Score	Shows total score, personalised feedback, and a Review button

Design Considerations
•	Theme: Clean, light background (#F5F7FA) with an indigo accent (#4F46E5) for a modern, trustworthy feel.
•	Colour coding: Green for Hack answers, Red for Myth answers — immediately intuitive.
•	CardView: The question statement sits inside a card to visually separate it from controls.
•	Accessibility: All buttons meet minimum touch-target height (56dp); text sizes are comfortable for reading on phones.
•	Scrollable layouts: ScrollView wraps every screen so nothing is cut off on smaller devices.
•	ViewBinding: Used throughout instead of findViewById for null-safety and cleaner code.

Project Structure
app/src/main/
•	java/com/example/lifehackapp/
•	MainActivity.kt      ← Welcome Screen
•	QuestionActivity.kt  ← Flashcard Question Screen
•	ScoreActivity.kt     ← Score & Review Screen
•	Flashcard.kt         ← Data class + Questions object
└── res/
•	layout/
•	activity_main.xml
•	activity_question.xml
•	activity_score.xml
    └── drawable/
•	review_card_bg.xml
Video Demonstration
I ran into many issues with the code (some above my level of understanding) and for that reason I cannot run my program
References
•	Android Developers. (2019). Android Developers. [online] Available at: https://developer.android.com.
•	Emeris, I. (n.d.). IIE Rubric.
•	GitHub (2024). GitHub Actions Documentation - GitHub Docs. [online] docs.github.com. Available at: https://docs.github.com/en/actions.
•	Kotlinlang.org. (2025). You will be redirected shortly. [online] Available at: https://kotlinlang.org/docs.
•	Youtu.be. (2026a). Available at: https://youtu.be/7tC5lm8yY7o?si=5_8dTc6iRvvJduuL [Accessed 20 Apr. 2026].
•	Youtu.be. (2026b). Available at: https://youtu.be/F9UC9DY-vIU?si=-0UxeJV9bRHMxMOC [Accessed 19 Apr. 2026].

