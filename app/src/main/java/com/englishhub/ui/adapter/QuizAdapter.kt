package com.englishhub.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.englishhub.R
import com.englishhub.data.local.entity.Quiz

class QuizAdapter(private val onQuizClicked: (String) -> Unit) : RecyclerView.Adapter<QuizAdapter.QuizViewHolder>() {

    private var quizList = listOf<Quiz>()

    fun submitList(list: List<Quiz>) {
        quizList = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuizViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_quiz, parent, false)
        return QuizViewHolder(view)
    }

    override fun onBindViewHolder(holder: QuizViewHolder, position: Int) {
        val item = quizList[position]
        holder.bind(item)
    }

    override fun getItemCount(): Int = quizList.size

    inner class QuizViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.tv_quiz_title)
        private val tvInfo: TextView = itemView.findViewById(R.id.tv_quiz_info)

        fun bind(quiz: Quiz) {
            tvTitle.text = quiz.titulo
            tvInfo.text = "Nivel: ${quiz.nivel} | ${quiz.numPreguntas} Preguntas"
            
            itemView.setOnClickListener {
                onQuizClicked(quiz.id)
            }
        }
    }
}
