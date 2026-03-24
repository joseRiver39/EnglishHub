package com.englishhub.ui.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0012J\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0012R\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0019"}, d2 = {"Lcom/englishhub/ui/viewmodel/LessonViewModel;", "Landroidx/lifecycle/ViewModel;", "lessonRepository", "Lcom/englishhub/repository/LessonRepository;", "(Lcom/englishhub/repository/LessonRepository;)V", "_currentLesson", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/englishhub/data/local/entity/Lesson;", "_lessons", "", "currentLesson", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentLesson", "()Lkotlinx/coroutines/flow/StateFlow;", "lessons", "getLessons", "getLessonById", "lessonId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadLessonDetail", "", "id", "loadLessonsForLevel", "nivel", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class LessonViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.englishhub.repository.LessonRepository lessonRepository = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.englishhub.data.local.entity.Lesson>> _lessons = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.englishhub.data.local.entity.Lesson>> lessons = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.englishhub.data.local.entity.Lesson> _currentLesson = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.englishhub.data.local.entity.Lesson> currentLesson = null;
    
    @javax.inject.Inject
    public LessonViewModel(@org.jetbrains.annotations.NotNull
    com.englishhub.repository.LessonRepository lessonRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.englishhub.data.local.entity.Lesson>> getLessons() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.englishhub.data.local.entity.Lesson> getCurrentLesson() {
        return null;
    }
    
    public final void loadLessonsForLevel(@org.jetbrains.annotations.NotNull
    java.lang.String nivel) {
    }
    
    public final void loadLessonDetail(@org.jetbrains.annotations.NotNull
    java.lang.String id) {
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object getLessonById(@org.jetbrains.annotations.NotNull
    java.lang.String lessonId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.englishhub.data.local.entity.Lesson> $completion) {
        return null;
    }
}