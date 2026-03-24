package com.englishhub.data.local.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\'J\u001c\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b0\u00072\u0006\u0010\t\u001a\u00020\u0005H\'J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\'\u00a8\u0006\r"}, d2 = {"Lcom/englishhub/data/local/dao/LessonDao;", "", "getLessonById", "Lcom/englishhub/data/local/entity/Lesson;", "lessonId", "", "getLessonsByNivel", "Lkotlinx/coroutines/flow/Flow;", "", "nivelParam", "insertLessons", "", "lessons", "app_debug"})
@androidx.room.Dao
public abstract interface LessonDao {
    
    @androidx.room.Query(value = "SELECT * FROM lessons WHERE nivel = :nivelParam ORDER BY numero ASC")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.englishhub.data.local.entity.Lesson>> getLessonsByNivel(@org.jetbrains.annotations.NotNull
    java.lang.String nivelParam);
    
    @androidx.room.Query(value = "SELECT * FROM lessons WHERE id = :lessonId")
    @org.jetbrains.annotations.Nullable
    public abstract com.englishhub.data.local.entity.Lesson getLessonById(@org.jetbrains.annotations.NotNull
    java.lang.String lessonId);
    
    @androidx.room.Insert(onConflict = 1)
    public abstract void insertLessons(@org.jetbrains.annotations.NotNull
    java.util.List<com.englishhub.data.local.entity.Lesson> lessons);
}