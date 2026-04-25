package com.example.lifehackapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class QuestionActivity : AppCompatActivity() {

    private val tag = "QuestionActivity"

    private var currentIndex = 0
    private var score = 0
    private var answered = false
    private val questions = Questions.list

    private lateinit var tvProgress: TextView
    private lateinit var tvStatement: TextView
    private lateinit var tvFeedback: TextView
    private lateinit var btnHack: Button
    private lateinit var btnMyth: Button
    private lateinit var btnNext: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question)

        Log.i(tag, "QuestionActivity created — ${questions.size} questions loaded")

        tvProgress  = findViewById(R.id.tvProgress)
        tvStatement = findViewById(R.id.tvStatement)
        tvFeedback  = findViewById(R.id.tvFeedback)
        btnHack     = findViewById(R.id.btnHack)
        btnMyth     = findViewById(R.id.btnMyth)
        btnNext     = findViewById(R.id.btnNext)

        loadQuestion()

        btnHack.setOnClickListener {
            if (!answered) {
                Log.d(tag, "User selected HACK for question $currentIndex")
                checkAnswer(userSaidHack = true)
            }
        }

        btnMyth.setOnClickListener {
            if (!answered) {
                Log.d(tag, "User selected MYTH for question $currentIndex")
                checkAnswer(userSaidHack = false)
            }
        }

        btnNext.setOnClickListener {
            Log.d(tag, "Next button clicked — moving from question $currentIndex")
            currentIndex++
            if (currentIndex < questions.size) {
                loadQuestion()
            } else {
                Log.i(tag, "Quiz complete. Score: $score / ${questions.size}")
                navigateToScore()
            }
        }
    }

    private fun loadQuestion() {
        answered = false
        val flashcard = questions[currentIndex]
        tvProgress.text = "Question ${currentIndex + 1} of ${questions.size}"
        tvStatement.text = flashcard.statement
        tvFeedback.visibility = View.INVISIBLE
        btnNext.visibility = View.INVISIBLE
        btnHack.isEnabled = true
        btnMyth.isEnabled = true
        Log.d(tag, "Loaded question $currentIndex: \"${flashcard.statement}\"")
    }

    private fun checkAnswer(userSaidHack: Boolean) {
        answered = true
        val flashcard = questions[currentIndex]
        val correct = (userSaidHack == flashcard.isHack)

        if (correct) {
            score++
            tvFeedback.text = "✅ Correct! ${flashcard.explanation}"
            Log.d(tag, "Correct answer on question $currentIndex. Score now $score")
        } else {
            tvFeedback.text = "❌ Wrong! ${flashcard.explanation}"
            Log.d(tag, "Wrong answer on question $currentIndex. Score stays at $score")
        }

        tvFeedback.visibility = View.VISIBLE
        btnNext.visibility = View.VISIBLE
        btnHack.isEnabled = false
        btnMyth.isEnabled = false
    }

    private fun navigateToScore() {
        val intent = Intent(this, ScoreActivity::class.java).apply {
            putExtra("SCORE", score)
            putExtra("TOTAL", questions.size)
            putExtra("STATEMENTS", questions.map { it.statement }.toTypedArray())
            putExtra("EXPLANATIONS", questions.map { it.explanation }.toTypedArray())
            putExtra("IS_HACK", questions.map { it.isHack }.toBooleanArray())
        }
        startActivity(intent)
        finish()
    }
}