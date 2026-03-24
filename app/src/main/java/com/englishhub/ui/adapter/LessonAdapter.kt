package com.englishhub.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.englishhub.R
import com.englishhub.data.local.entity.Lesson

class LessonAdapter(private val onLessonClicked: (String) -> Unit) : RecyclerView.Adapter<LessonAdapter.LessonViewHolder>() {

    private var lessonList = listOf<Lesson>()

    fun submitList(list: List<Lesson>) {
        lessonList = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LessonViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_lesson, parent, false)
        return LessonViewHolder(view)
    }

    override fun onBindViewHolder(holder: LessonViewHolder, position: Int) {
        val item = lessonList[position]
        holder.bind(item)
    }

    override fun getItemCount(): Int = lessonList.size

    inner class LessonViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.tv_lesson_title)
        private val tvDesc: TextView = itemView.findViewById(R.id.tv_lesson_desc)
        private val tvTime: TextView = itemView.findViewById(R.id.tv_lesson_time)

        fun bind(lesson: Lesson) {
            tvTitle.text = "Lección ${lesson.numero}: ${lesson.titulo}"
            tvDesc.text = lesson.contenidoHtml
            tvTime.text = "Duración estimada: ${lesson.duracionMinutos} min"
            
            itemView.setOnClickListener {
                onLessonClicked(lesson.id)
            }
        }
    }
}
