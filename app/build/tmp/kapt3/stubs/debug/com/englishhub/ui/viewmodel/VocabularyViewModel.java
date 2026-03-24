package com.englishhub.ui.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/englishhub/ui/viewmodel/VocabularyViewModel;", "Landroidx/lifecycle/ViewModel;", "vocabularyRepository", "Lcom/englishhub/repository/VocabularyRepository;", "(Lcom/englishhub/repository/VocabularyRepository;)V", "_vocabularyList", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/englishhub/data/local/entity/Vocabulary;", "vocabularyList", "Lkotlinx/coroutines/flow/StateFlow;", "getVocabularyList", "()Lkotlinx/coroutines/flow/StateFlow;", "loadAllVocabulary", "", "markAsLearned", "id", "", "learned", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class VocabularyViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.englishhub.repository.VocabularyRepository vocabularyRepository = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.englishhub.data.local.entity.Vocabulary>> _vocabularyList = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.englishhub.data.local.entity.Vocabulary>> vocabularyList = null;
    
    @javax.inject.Inject
    public VocabularyViewModel(@org.jetbrains.annotations.NotNull
    com.englishhub.repository.VocabularyRepository vocabularyRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.englishhub.data.local.entity.Vocabulary>> getVocabularyList() {
        return null;
    }
    
    public final void loadAllVocabulary() {
    }
    
    public final void markAsLearned(@org.jetbrains.annotations.NotNull
    java.lang.String id, boolean learned) {
    }
}