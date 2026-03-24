package com.englishhub.data.local.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\'J\u001c\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00030\b2\u0006\u0010\n\u001a\u00020\u0006H\'J\u0016\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\'J\u0016\u0010\u000e\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H\'\u00a8\u0006\u0010"}, d2 = {"Lcom/englishhub/data/local/dao/QuizDao;", "", "getQuestionsForQuiz", "", "Lcom/englishhub/data/local/entity/Question;", "quizId", "", "getQuizzesByNivel", "Lkotlinx/coroutines/flow/Flow;", "Lcom/englishhub/data/local/entity/Quiz;", "nivelParam", "insertQuestions", "", "questions", "insertQuizzes", "quizzes", "app_debug"})
@androidx.room.Dao
public abstract interface QuizDao {
    
    @androidx.room.Query(value = "SELECT * FROM quizzes WHERE nivel = :nivelParam")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.englishhub.data.local.entity.Quiz>> getQuizzesByNivel(@org.jetbrains.annotations.NotNull
    java.lang.String nivelParam);
    
    @androidx.room.Query(value = "SELECT * FROM questions WHERE quizId = :quizId")
    @org.jetbrains.annotations.NotNull
    public abstract java.util.List<com.englishhub.data.local.entity.Question> getQuestionsForQuiz(@org.jetbrains.annotations.NotNull
    java.lang.String quizId);
    
    @androidx.room.Insert(onConflict = 1)
    public abstract void insertQuizzes(@org.jetbrains.annotations.NotNull
    java.util.List<com.englishhub.data.local.entity.Quiz> quizzes);
    
    @androidx.room.Insert(onConflict = 1)
    public abstract void insertQuestions(@org.jetbrains.annotations.NotNull
    java.util.List<com.englishhub.data.local.entity.Question> questions);
}