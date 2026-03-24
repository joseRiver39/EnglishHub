package com.englishhub.ui.fragment

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.englishhub.R
import com.englishhub.ui.viewmodel.LessonViewModel
import com.englishhub.ui.viewmodel.HomeViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LessonDetailFragment : Fragment(R.layout.fragment_lesson_detail) {

    private val viewModel: LessonViewModel by viewModels()
    private val homeViewModel: HomeViewModel by viewModels()
    private var lessonId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lessonId = arguments?.getString("lessonId")
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvTitle = view.findViewById<TextView>(R.id.tv_lesson_title)
        val tvLevel = view.findViewById<TextView>(R.id.tv_lesson_level)
        val tvContent = view.findViewById<TextView>(R.id.tv_lesson_content)
        val btnComplete = view.findViewById<Button>(R.id.btn_complete_lesson)

        lessonId?.let { id ->
            viewModel.loadLessonDetail(id)
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.currentLesson.collectLatest { lesson ->
                if (lesson != null) {
                    tvTitle.text = lesson.titulo
                    tvLevel.text = "Nivel: ${lesson.nivel}"
                    tvContent.text = lesson.contenidoHtml
                } else if (lessonId != null) {
                    // Si después de cargar sigue siendo null, algo falló en la DB
                    tvTitle.text = "Cargando..."
                }
            }
        }

        btnComplete.setOnClickListener {
            homeViewModel.addPoints("user1", 10)
            Toast.makeText(requireContext(), "¡Lección completada! +10 puntos", Toast.LENGTH_SHORT).show()
            findNavController().popBackStack()
        }
    }
}
