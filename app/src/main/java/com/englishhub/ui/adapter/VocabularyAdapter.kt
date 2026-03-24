package com.englishhub.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.englishhub.R
import com.englishhub.data.local.entity.Vocabulary
import android.widget.CheckBox
import android.widget.ImageButton

class VocabularyAdapter(
    private val onLearnedChanged: (String, Boolean) -> Unit,
    private val onPlayAudio: (String) -> Unit
) : RecyclerView.Adapter<VocabularyAdapter.VocabularyViewHolder>() {

    private var vocabList = listOf<Vocabulary>()

    fun submitList(list: List<Vocabulary>) {
        vocabList = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VocabularyViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_vocabulary, parent, false)
        return VocabularyViewHolder(view)
    }

    override fun onBindViewHolder(holder: VocabularyViewHolder, position: Int) {
        val item = vocabList[position]
        holder.bind(item)
    }

    override fun getItemCount(): Int = vocabList.size

    inner class VocabularyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvEn: TextView = itemView.findViewById(R.id.tv_english_word)
        private val tvEs: TextView = itemView.findViewById(R.id.tv_spanish_word)
        private val cbLearned: CheckBox = itemView.findViewById(R.id.cb_learned)
        private val btnPlay: ImageButton = itemView.findViewById(R.id.btn_play_audio)

        fun bind(vocab: Vocabulary) {
            tvEn.text = vocab.palabraEn
            tvEs.text = vocab.palabraEs
            cbLearned.setOnCheckedChangeListener(null)
            cbLearned.isChecked = vocab.aprendida
            
            cbLearned.setOnCheckedChangeListener { _, isChecked ->
                onLearnedChanged(vocab.id, isChecked)
            }

            btnPlay.setOnClickListener {
                onPlayAudio(vocab.palabraEn)
            }
        }
    }
}
