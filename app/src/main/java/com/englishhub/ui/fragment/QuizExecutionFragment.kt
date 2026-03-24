package com.englishhub.ui.fragment

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.englishhub.R
import com.englishhub.data.local.entity.Question
import com.englishhub.ui.viewmodel.QuizViewModel
import com.englishhub.ui.viewmodel.HomeViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class QuizExecutionFragment : Fragment(R.layout.fragment_quiz_execution) {

    private val viewModel: QuizViewModel by viewModels()
    private val homeViewModel: HomeViewModel by viewModels()
    private var questions: List<Question> = emptyList()
    private var currentIndex = 0
    private var score = 0
    private var quizId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        quizId = arguments?.getString("quizId")
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvIndex = view.findViewById<TextView>(R.id.tv_question_index)
        val tvContent = view.findViewById<TextView>(R.id.tv_question_content)
        val rgOptions = view.findViewById<RadioGroup>(R.id.rg_options)
        val btnNext = view.findViewById<Button>(R.id.btn_next_question)

        quizId?.let { viewModel.loadQuestionsForQuiz(it) }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.currentQuestions.collectLatest { list ->
                if (list.isNotEmpty()) {
                    questions = list
                    showQuestion(tvIndex, tvContent, rgOptions, btnNext)
                }
            }
        }

        btnNext.setOnClickListener {
            val checkedId = rgOptions.checkedRadioButtonId
            if (checkedId != -1) {
                val selectedOption = view.findViewById<RadioButton>(checkedId).text.toString()
                if (selectedOption == questions[currentIndex].respuestaCorrecta) {
                    score++
                }
                
                currentIndex++
                if (currentIndex < questions.size) {
                    showQuestion(tvIndex, tvContent, rgOptions, btnNext)
                } else {
                    val finalPoints = score * 5
                    homeViewModel.addPoints("user1", finalPoints)
                    Toast.makeText(requireContext(), "¡Quiz Terminado! Ganaste $finalPoints puntos. Puntuación: $score/${questions.size}", Toast.LENGTH_LONG).show()
                    findNavController().popBackStack()
                }
            }
        }

        rgOptions.setOnCheckedChangeListener { _, _ ->
            btnNext.isEnabled = true
        }
    }

    private fun showQuestion(tvIndex: TextView, tvContent: TextView, rgOptions: RadioGroup, btnNext: Button) {
        val q = questions[currentIndex]
        tvIndex.text = "Pregunta ${currentIndex + 1} de ${questions.size}"
        tvContent.text = q.contenidoEs
        
        rgOptions.removeAllViews()
        val options = q.opciones.split(",")
        options.forEach { opt ->
            val rb = RadioButton(requireContext()).apply {
                text = opt.trim()
                id = View.generateViewId()
                setPadding(16, 16, 16, 16)
            }
            rgOptions.addView(rb)
        }
        
        btnNext.isEnabled = false
        rgOptions.clearCheck()
    }
}
