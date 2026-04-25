package com.example.lifehackapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class ScoreActivity : AppCompatActivity() {

    private val tag = "ScoreActivity"

    private lateinit var tvScore: TextView
    private lateinit var tvFeedback: TextView
    private lateinit var btnReview: Button
    private lateinit var btnPlayAgain: Button
    private lateinit var reviewContainer: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_score)

        val score        = intent.getIntExtra("SCORE", 0)
        val total        = intent.getIntExtra("TOTAL", 5)
        val statements   = intent.getStringArrayExtra("STATEMENTS") ?: emptyArray()
        val explanations = intent.getStringArrayExtra("EXPLANATIONS") ?: emptyArray()
        val isHack       = intent.getBooleanArrayExtra("IS_HACK") ?: BooleanArray(total)

        Log.i(tag, "ScoreActivity created — score: $score / $total")

        tvScore         = findViewById(R.id.tvScore)
        tvFeedback      = findViewById(R.id.tvFeedback)
        btnReview       = findViewById(R.id.btnReview)
        btnPlayAgain    = findViewById(R.id.btnPlayAgain)
        reviewContainer = findViewById(R.id.reviewContainer)

        tvScore.text = "You scored $score out of $total"

        val feedback = when {
            score == total     -> "🏆 Master Hacker! You know your stuff!"
            score >= total - 1 -> "🔥 Almost perfect — sharp instincts!"
            score >= total / 2 -> "👍 Not bad! Keep questioning everything."
            else               -> "🛡️ Stay Safe Online! Brush up on your hacks."
        }
        tvFeedback.text = feedback
        Log.d(tag, "Feedback shown: $feedback")

        reviewContainer.visibility = View.GONE

        btnReview.setOnClickListener {
            Log.d(tag, "Review button tapped")
            if (reviewContainer.visibility == View.VISIBLE) {
                reviewContainer.visibility = View.GONE
                btnReview.text = "Review Answers"
            } else {
                if (reviewContainer.childCount == 0) {
                    buildReviewList(statements, explanations, isHack)
                }
                reviewContainer.visibility = View.VISIBLE
                btnReview.text = "Hide Review"
            }
        }

        btnPlayAgain.setOnClickListener {
            Log.d(tag, "Play Again tapped — returning to MainActivity")
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }

    private fun buildReviewList(
        statements: Array<String>,
        explanations: Array<String>,
        isHack: BooleanArray
    ) {
        statements.forEachIndexed { index, statement ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(24, 24, 24, 24)
                setBackgroundResource(R.drawable.review_card_bg)
                val lp = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                lp.setMargins(0, 0, 0, 24)
                layoutParams = lp
            }

            val tvStatement = TextView(this).apply {
                text = "${index + 1}. $statement"
                textSize = 15f
                setTextColor(ContextCompat.getColor(this@ScoreActivity, R.color.textPrimary))
            }

            val label = if (isHack[index]) "✅ HACK" else "❌ MYTH"
            val tvLabel = TextView(this).apply {
                text = label
                textSize = 13f
                setPadding(0, 8, 0, 4)
                setTextColor(
                    if (isHack[index])
                        ContextCompat.getColor(this@ScoreActivity, R.color.hackGreen)
                    else
                        ContextCompat.getColor(this@ScoreActivity, R.color.mythRed)
                )
            }

            val tvExplanation = TextView(this).apply {
                text = explanations[index]
                textSize = 13f
                setTextColor(ContextCompat.getColor(this@ScoreActivity, R.color.textSecondary))
            }

            card.addView(tvStatement)
            card.addView(tvLabel)
            card.addView(tvExplanation)
            reviewContainer.addView(card)
            Log.d(tag, "Review card added for question $index")
        }
    }
}