package com.englishhub.repository;

@javax.inject.Singleton
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0011\u0010\u0007\u001a\u00020\bH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\tJ\u001b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000eJ\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00110\u00102\u0006\u0010\u0012\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0013"}, d2 = {"Lcom/englishhub/repository/LessonRepository;", "", "lessonDao", "Lcom/englishhub/data/local/dao/LessonDao;", "userDao", "Lcom/englishhub/data/local/dao/UserDao;", "(Lcom/englishhub/data/local/dao/LessonDao;Lcom/englishhub/data/local/dao/UserDao;)V", "checkAndPrepopulate", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLessonDetail", "Lcom/englishhub/data/local/entity/Lesson;", "lessonId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLessonsForLevel", "Lkotlinx/coroutines/flow/Flow;", "", "nivel", "app_debug"})
public final class LessonRepository {
    @org.jetbrains.annotations.NotNull
    private final com.englishhub.data.local.dao.LessonDao lessonDao = null;
    @org.jetbrains.annotations.NotNull
    private final com.englishhub.data.local.dao.UserDao userDao = null;
    
    @javax.inject.Inject
    public LessonRepository(@org.jetbrains.annotations.NotNull
    com.englishhub.data.local.dao.LessonDao lessonDao, @org.jetbrains.annotations.NotNull
    com.englishhub.data.local.dao.UserDao userDao) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object checkAndPrepopulate(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.englishhub.data.local.entity.Lesson>> getLessonsForLevel(@org.jetbrains.annotations.NotNull
    java.lang.String nivel) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object getLessonDetail(@org.jetbrains.annotations.NotNull
    java.lang.String lessonId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.englishhub.data.local.entity.Lesson> $completion) {
        return null;
    }
}