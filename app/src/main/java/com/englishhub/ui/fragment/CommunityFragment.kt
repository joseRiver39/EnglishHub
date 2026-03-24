package com.englishhub.ui.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.englishhub.R
import com.englishhub.ui.adapter.LeaderboardAdapter
import com.englishhub.ui.viewmodel.CommunityViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class CommunityFragment : Fragment(R.layout.fragment_community) {

    private val viewModel: CommunityViewModel by viewModels()
    private lateinit var adapter: LeaderboardAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvLeaderboard = view.findViewById<RecyclerView>(R.id.rv_leaderboard)
        adapter = LeaderboardAdapter()
        rvLeaderboard.layoutManager = LinearLayoutManager(requireContext())
        rvLeaderboard.adapter = adapter

        viewModel.loadLeaderboard()

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.topUsers.collectLatest { list ->
                adapter.submitList(list)
            }
        }
    }
}
