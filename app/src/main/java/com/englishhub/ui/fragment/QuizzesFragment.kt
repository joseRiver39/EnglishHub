package com.englishhub.ui.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.englishhub.R
import com.englishhub.ui.adapter.QuizAdapter
import com.englishhub.ui.viewmodel.QuizViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class QuizzesFragment : Fragment(R.layout.fragment_quizzes) {

    private val viewModel: QuizViewModel by viewModels()
    private lateinit var adapter: QuizAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvQuizzes = view.findViewById<RecyclerView>(R.id.rv_quizzes)
        adapter = QuizAdapter { quizId ->
            val bundle = Bundle().apply {
                putString("quizId", quizId)
            }
            findNavController().navigate(R.id.nav_quiz_execution, bundle)
        }
        rvQuizzes.layoutManager = LinearLayoutManager(requireContext())
        rvQuizzes.adapter = adapter

        viewModel.loadQuizzesForLevel("A1")

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.quizzes.collectLatest { list ->
                adapter.submitList(list)
            }
        }
    }
}
