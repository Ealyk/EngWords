package com.example.translater

import android.os.Bundle
import android.util.Log
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.util.Consumer
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import com.example.translater.databinding.ActivityLearnWordBinding

class MainActivity : AppCompatActivity() {

    private var _binding: ActivityLearnWordBinding? = null
    private val binding
        get() = _binding ?: throw IllegalStateException("Binding for ActivityWordBinding must not br null")


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        _binding = ActivityLearnWordBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.learnWorld)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val trainer = LearnWordsTrainer()
        showNextQuestion(trainer)
        with(binding) {
            btnContinue.setOnClickListener {
                containerResult.isVisible = false
                markAnswerNatural(containerFirstAnswer, tvVariant1, tvValue1)
                markAnswerNatural(containerSecondAnswer, tvVariant2, tvValue2)
                markAnswerNatural(containerThirdAnswer, tvVariant3, tvValue3)
                markAnswerNatural(containerFourthAnswer, tvVariant4, tvValue4)

                showNextQuestion(trainer)
            }
            btnSkip.setOnClickListener {
                showNextQuestion(trainer)
            }
            ibClose.setOnClickListener {
                finish()
            }
        }

    }

    private fun showNextQuestion(trainer: LearnWordsTrainer) {
        val firstQuestion: Question? = trainer.getNextQuestion()
        with(binding) {
            if (firstQuestion == null || firstQuestion.variants.size < NUMBERS_OF_ANSWERS) {
                tvQuestionWord.isVisible = false
                containerVariants.isVisible = false
                btnSkip.text = "Complete!"
            }
            else {
                btnSkip.isVisible = true
                tvQuestionWord.isVisible = true
                tvQuestionWord.text = firstQuestion.correctAnswer.original

                tvValue1.text = firstQuestion.variants[0].translate
                tvValue2.text = firstQuestion.variants[1].translate
                tvValue3.text = firstQuestion.variants[2].translate
                tvValue4.text = firstQuestion.variants[3].translate

                containerFirstAnswer.setOnClickListener {
                    if (trainer.checkAnswer(0)) {
                        markAnswerCorrect(containerFirstAnswer, tvVariant1, tvValue1)
                        showResultMessage(true)
                    } else {
                        markAnswerWrong(containerFirstAnswer, tvVariant1, tvValue1)
                        showResultMessage(false)
                    }
                }
                containerSecondAnswer.setOnClickListener {
                    if (trainer.checkAnswer(1)) {
                        markAnswerCorrect(containerSecondAnswer, tvVariant2, tvValue2)
                        showResultMessage(true)
                    } else {
                        markAnswerWrong(containerSecondAnswer, tvVariant2, tvValue2)
                        showResultMessage(false)
                    }
                }
                containerThirdAnswer.setOnClickListener {
                    if (trainer.checkAnswer(2)) {
                        markAnswerCorrect(containerThirdAnswer, tvVariant3, tvValue3)
                        showResultMessage(true)
                    } else {
                        markAnswerWrong(containerThirdAnswer, tvVariant3, tvValue3)
                        showResultMessage(false)
                    }
                }
                containerFourthAnswer.setOnClickListener {
                    if (trainer.checkAnswer(3)) {
                        markAnswerCorrect(containerFourthAnswer, tvVariant4, tvValue4)
                        showResultMessage(true)
                    } else {
                        markAnswerWrong(containerFourthAnswer, tvVariant4, tvValue4)
                        showResultMessage(false)
                    }
                }
            }
        }
    }

    private fun markAnswerNatural(
        containerAnswer: LinearLayout,
        tvVariant: TextView,
        tvValue: TextView
    ) {


        containerAnswer.background = ContextCompat.getDrawable(
            this@MainActivity,
            R.drawable.shape_rouded_containers
                )


        tvVariant.apply {
            background = ContextCompat.getDrawable(
                this@MainActivity,
                R.drawable.shape_rounded_variants
            )
            setTextColor(
                ContextCompat.getColor(
                    this@MainActivity,
                    R.color.textVariantsColor
                )
            )
        }



        tvValue.setTextColor(
            ContextCompat.getColor(
                this@MainActivity,
                R.color.textVariantsColor
            )
        )


        }


    private fun markAnswerWrong (
        containerAnswer: LinearLayout,
        tvVariant: TextView,
        tvValue: TextView
    ) {

        tvVariant.apply {
            background = ContextCompat.getDrawable (
                this@MainActivity,
                R.drawable.shape_rounded_variant_wrong
            )
            setTextColor(
                ContextCompat.getColor(
                    this@MainActivity,
                    R.color.white
                )
            )
        }

        containerAnswer.background = ContextCompat.getDrawable(
            this@MainActivity,
            R.drawable.shape_rounded_conteiner_wrong
        )
        tvValue.setTextColor(
            ContextCompat.getColor(
                this@MainActivity,
                R.color.wrongAnswerColor
            )
        )

    }

    private fun markAnswerCorrect(
        containerAnswer: LinearLayout,
        tvVariant: TextView,
        tvValue: TextView
    ) {

        containerAnswer.background = ContextCompat.getDrawable(
            this@MainActivity,
            R.drawable.shape_rounded_container_correct
        )
        tvVariant.apply {
            background = ContextCompat.getDrawable(
                this@MainActivity,
                R.drawable.shape_variant_rounded_correct
            )
            setTextColor(
                ContextCompat.getColor(
                    this@MainActivity,
                    R.color.white
                )
            )
        }
        tvValue.setTextColor(
            ContextCompat.getColor(
                this@MainActivity,
                R.color.correctAnswerColor
            )
        )

    }
    private fun showResultMessage(isCorrect: Boolean) {

        val color: Int
        val messageText: String
        val resultIconResource: Int

        if (isCorrect) {
            color = ContextCompat.getColor(this@MainActivity, R.color.correctAnswerColor)
            resultIconResource = R.drawable.ic_correct
            messageText = getString(R.string.title_correct)
            Log.i("resultMessage", messageText)
        }
        else {
            color = ContextCompat.getColor(this@MainActivity, R.color.wrongAnswerColor)
            resultIconResource = R.drawable.ic_wrong
            messageText = getString(R.string.title_wrong)
            Log.i("resultMessage", messageText)
        }

        with(binding) {
            btnSkip.isVisible = false
            btnContinue.isVisible = true
            btnContinue.setTextColor(color)
            containerResult.setBackgroundColor(color)
            ivResult.setImageResource(resultIconResource)
            tvResult.text = messageText
            containerResult.isVisible = true
        }
    }
}