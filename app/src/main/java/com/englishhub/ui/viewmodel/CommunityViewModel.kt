package com.englishhub.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.englishhub.data.local.entity.User
import com.englishhub.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CommunityViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _topUsers = MutableStateFlow<List<User>>(emptyList())
    val topUsers: StateFlow<List<User>> = _topUsers

    fun loadLeaderboard() {
        // En una app real esto vendría de Firebase. 
        // Aquí simulamos cargando el usuario local y algunos mocks.
        viewModelScope.launch {
            // Mocking top users
            _topUsers.value = listOf(
                User("u1", "Carlos", "", "B2", 1500, 0),
                User("u2", "Elena", "", "B1", 1200, 0),
                User("u3", "Mario", "", "A2", 900, 0)
            ).sortedByDescending { it.puntosTotales }
        }
    }
}
