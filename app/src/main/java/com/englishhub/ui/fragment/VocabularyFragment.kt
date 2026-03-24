package com.englishhub.ui.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.englishhub.R
import com.englishhub.ui.adapter.VocabularyAdapter
import com.englishhub.ui.viewmodel.VocabularyViewModel
import com.englishhub.utils.AudioPlayer
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class VocabularyFragment : Fragment(R.layout.fragment_vocabulary) {
    
    private val viewModel: VocabularyViewModel by viewModels()
    private lateinit var adapter: VocabularyAdapter

    @Inject
    lateinit var audioPlayer: AudioPlayer

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val rvVocabulary = view.findViewById<RecyclerView>(R.id.rv_vocabulary)
        adapter = VocabularyAdapter(
            onLearnedChanged = { id, learned ->
                viewModel.markAsLearned(id, learned)
            },
            onPlayAudio = { palabra ->
                // Usamos Google Translate TTS como fallback gratuito para que la app sea funcional
                val audioUrl = "https://translate.google.com/translate_tts?ie=UTF-8&client=tw-ob&q=$palabra&tl=en"
                audioPlayer.playAudio(audioUrl)
            }
        )
        rvVocabulary.layoutManager = LinearLayoutManager(requireContext())
        rvVocabulary.adapter = adapter

        viewModel.loadAllVocabulary()

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.vocabularyList.collectLatest { list ->
                adapter.submitList(list)
            }
        }
    }
}
