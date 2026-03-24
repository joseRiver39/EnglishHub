package com.englishhub.repository

import com.englishhub.data.local.dao.VocabularyDao
import com.englishhub.data.local.entity.Vocabulary
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VocabularyRepository @Inject constructor(
    private val vocabularyDao: VocabularyDao
) {
    fun getAllVocabulary(): Flow<List<Vocabulary>> = vocabularyDao.getAllVocabulary()

    fun getVocabularyByCategory(category: String): Flow<List<Vocabulary>> = 
        vocabularyDao.getVocabularyByCategoria(category)

    suspend fun markAsLearned(id: String, learned: Boolean) {
        vocabularyDao.updateAprendida(id, learned)
    }
}
