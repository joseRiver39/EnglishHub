package com.englishhub.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.englishhub.R
import com.englishhub.data.local.entity.User

class LeaderboardAdapter : RecyclerView.Adapter<LeaderboardAdapter.UserViewHolder>() {

    private var userList = listOf<User>()

    fun submitList(list: List<User>) {
        userList = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_user_leaderboard, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = userList[position]
        holder.bind(user, position + 1)
    }

    override fun getItemCount(): Int = userList.size

    inner class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvRank: TextView = itemView.findViewById(R.id.tv_rank)
        private val tvName: TextView = itemView.findViewById(R.id.tv_user_name)
        private val tvPoints: TextView = itemView.findViewById(R.id.tv_user_points)

        fun bind(user: User, rank: Int) {
            tvRank.text = "#$rank"
            tvName.text = user.nombre
            tvPoints.text = "${user.puntosTotales} pts"
        }
    }
}
