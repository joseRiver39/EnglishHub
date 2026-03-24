package com.englishhub.ui.fragment

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.englishhub.R
import com.englishhub.ui.viewmodel.HomeViewModel
import android.widget.Button
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeFragment : Fragment(R.layout.fragment_home) {
    
    private val viewModel: HomeViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val tvGreeting = view.findViewById<TextView>(R.id.tv_greeting)
        val tvLevelPoints = view.findViewById<TextView>(R.id.tv_level_points)
        val btnStart = view.findViewById<Button>(R.id.btn_start_lesson)

        btnStart.setOnClickListener {
            val bundle = Bundle().apply {
                putString("lessonId", "l1")
            }
            findNavController().navigate(R.id.nav_lesson_detail, bundle)
        }

        // Mock login de user1, ya que no hay login screen implementado full aun
        viewModel.loadUser("user1")

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.userState.collectLatest { user ->
                if (user != null) {
                    tvGreeting.text = "Hola, ${user.nombre}!"
                    tvLevelPoints.text = "Nivel: ${user.nivelActual} | Puntos: ${user.puntosTotales}"
                }
            }
        }
    }
}
