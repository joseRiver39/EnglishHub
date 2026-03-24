package com.englishhub.ui.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0014R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e\u00a8\u0006\u0017"}, d2 = {"Lcom/englishhub/ui/viewmodel/QuizViewModel;", "Landroidx/lifecycle/ViewModel;", "quizRepository", "Lcom/englishhub/repository/QuizRepository;", "(Lcom/englishhub/repository/QuizRepository;)V", "_currentQuestions", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/englishhub/data/local/entity/Question;", "_quizzes", "Lcom/englishhub/data/local/entity/Quiz;", "currentQuestions", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentQuestions", "()Lkotlinx/coroutines/flow/StateFlow;", "quizzes", "getQuizzes", "loadQuestionsForQuiz", "", "quizId", "", "loadQuizzesForLevel", "nivel", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class QuizViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.englishhub.repository.QuizRepository quizRepository = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.englishhub.data.local.entity.Quiz>> _quizzes = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.englishhub.data.local.entity.Quiz>> quizzes = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.englishhub.data.local.entity.Question>> _currentQuestions = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.englishhub.data.local.entity.Question>> currentQuestions = null;
    
    @javax.inject.Inject
    public QuizViewModel(@org.jetbrains.annotations.NotNull
    com.englishhub.repository.QuizRepository quizRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.englishhub.data.local.entity.Quiz>> getQuizzes() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.englishhub.data.local.entity.Question>> getCurrentQuestions() {
        return null;
    }
    
    public final void loadQuizzesForLevel(@org.jetbrains.annotations.NotNull
    java.lang.String nivel) {
    }
    
    public final void loadQuestionsForQuiz(@org.jetbrains.annotations.NotNull
    java.lang.String quizId) {
    }
}