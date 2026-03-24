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
import com.englishhub.ui.adapter.LessonAdapter
import com.englishhub.ui.viewmodel.LessonViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LessonsFragment : Fragment(R.layout.fragment_lessons) {

    private val viewModel: LessonViewModel by viewModels()
    private lateinit var adapter: LessonAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val rvLessons = view.findViewById<RecyclerView>(R.id.rv_lessons)
        adapter = LessonAdapter { lessonId ->
            val bundle = Bundle().apply {
                putString("lessonId", lessonId)
            }
            findNavController().navigate(R.id.nav_lesson_detail, bundle)
        }
        rvLessons.layoutManager = LinearLayoutManager(requireContext())
        rvLessons.adapter = adapter

        // Cargamos lecciones A1 por defecto como indica el mock
        viewModel.loadLessonsForLevel("A1")

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.lessons.collectLatest { list ->
                adapter.submitList(list)
            }
        }
    }
}
