package com.englishhub.ui.fragment

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.englishhub.R
import com.englishhub.ui.viewmodel.HomeViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ProfileFragment : Fragment(R.layout.fragment_profile) {

    private val homeViewModel: HomeViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvName = view.findViewById<TextView>(R.id.tv_profile_name)
        val tvLevel = view.findViewById<TextView>(R.id.tv_profile_level)
        val tvPoints = view.findViewById<TextView>(R.id.tv_profile_points)

        homeViewModel.loadUser("user1")

        viewLifecycleOwner.lifecycleScope.launch {
            homeViewModel.userState.collectLatest { user ->
                user?.let {
                    tvName.text = it.nombre
                    tvLevel.text = "Nivel: ${it.nivelActual}"
                    tvPoints.text = "${it.puntosTotales} pts"
                }
            }
        }
    }
}
