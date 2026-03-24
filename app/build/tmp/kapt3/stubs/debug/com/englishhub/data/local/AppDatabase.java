package com.englishhub.data.local;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&\u00a8\u0006\u000b"}, d2 = {"Lcom/englishhub/data/local/AppDatabase;", "Landroidx/room/RoomDatabase;", "()V", "lessonDao", "Lcom/englishhub/data/local/dao/LessonDao;", "quizDao", "Lcom/englishhub/data/local/dao/QuizDao;", "userDao", "Lcom/englishhub/data/local/dao/UserDao;", "vocabularyDao", "Lcom/englishhub/data/local/dao/VocabularyDao;", "app_debug"})
@androidx.room.Database(entities = {com.englishhub.data.local.entity.User.class, com.englishhub.data.local.entity.Lesson.class, com.englishhub.data.local.entity.Vocabulary.class, com.englishhub.data.local.entity.Quiz.class, com.englishhub.data.local.entity.Question.class, com.englishhub.data.local.entity.UserProgress.class, com.englishhub.data.local.entity.Achievement.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    
    public AppDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public abstract com.englishhub.data.local.dao.UserDao userDao();
    
    @org.jetbrains.annotations.NotNull
    public abstract com.englishhub.data.local.dao.LessonDao lessonDao();
    
    @org.jetbrains.annotations.NotNull
    public abstract com.englishhub.data.local.dao.VocabularyDao vocabularyDao();
    
    @org.jetbrains.annotations.NotNull
    public abstract com.englishhub.data.local.dao.QuizDao quizDao();
}