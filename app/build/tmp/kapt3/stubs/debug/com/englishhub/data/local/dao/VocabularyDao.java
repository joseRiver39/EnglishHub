package com.englishhub.data.local.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\'J\u001c\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0007\u001a\u00020\bH\'J\u0016\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\'J\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\'\u00a8\u0006\u0010"}, d2 = {"Lcom/englishhub/data/local/dao/VocabularyDao;", "", "getAllVocabulary", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/englishhub/data/local/entity/Vocabulary;", "getVocabularyByCategoria", "categoriaParam", "", "insertVocabulary", "", "vocabulary", "updateAprendida", "id", "aprendida", "", "app_debug"})
@androidx.room.Dao
public abstract interface VocabularyDao {
    
    @androidx.room.Query(value = "SELECT * FROM vocabulary")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.englishhub.data.local.entity.Vocabulary>> getAllVocabulary();
    
    @androidx.room.Query(value = "SELECT * FROM vocabulary WHERE categoria = :categoriaParam")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.englishhub.data.local.entity.Vocabulary>> getVocabularyByCategoria(@org.jetbrains.annotations.NotNull
    java.lang.String categoriaParam);
    
    @androidx.room.Insert(onConflict = 1)
    public abstract void insertVocabulary(@org.jetbrains.annotations.NotNull
    java.util.List<com.englishhub.data.local.entity.Vocabulary> vocabulary);
    
    @androidx.room.Query(value = "UPDATE vocabulary SET aprendida = :aprendida WHERE id = :id")
    public abstract void updateAprendida(@org.jetbrains.annotations.NotNull
    java.lang.String id, boolean aprendida);
}