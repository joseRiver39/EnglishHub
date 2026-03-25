package com.englishhub.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.englishhub.data.local.entity.Vocabulary
import kotlinx.coroutines.flow.Flow

@Dao
interface VocabularyDao {
    @Query("SELECT * FROM vocabulary")
    fun getAllVocabulary(): Flow<List<Vocabulary>>

    @Query("SELECT * FROM vocabulary WHERE categoria = :categoriaParam")
    fun getVocabularyByCategoria(categoriaParam: String): Flow<List<Vocabulary>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVocabulary(vocabulary: List<Vocabulary>)

    @Query("UPDATE vocabulary SET aprendida = :aprendida WHERE id = :id")
    suspend fun updateAprendida(id: String, aprendida: Boolean)
}
