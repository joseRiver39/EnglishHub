package com.englishhub.ui.fragment;

@dagger.hilt.android.AndroidEntryPoint
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0017"}, d2 = {"Lcom/englishhub/ui/fragment/VocabularyFragment;", "Landroidx/fragment/app/Fragment;", "()V", "adapter", "Lcom/englishhub/ui/adapter/VocabularyAdapter;", "audioPlayer", "Lcom/englishhub/utils/AudioPlayer;", "getAudioPlayer", "()Lcom/englishhub/utils/AudioPlayer;", "setAudioPlayer", "(Lcom/englishhub/utils/AudioPlayer;)V", "viewModel", "Lcom/englishhub/ui/viewmodel/VocabularyViewModel;", "getViewModel", "()Lcom/englishhub/ui/viewmodel/VocabularyViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onViewCreated", "", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "app_debug"})
public final class VocabularyFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.NotNull
    private final kotlin.Lazy viewModel$delegate = null;
    private com.englishhub.ui.adapter.VocabularyAdapter adapter;
    @javax.inject.Inject
    public com.englishhub.utils.AudioPlayer audioPlayer;
    
    public VocabularyFragment() {
        super();
    }
    
    private final com.englishhub.ui.viewmodel.VocabularyViewModel getViewModel() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.englishhub.utils.AudioPlayer getAudioPlayer() {
        return null;
    }
    
    public final void setAudioPlayer(@org.jetbrains.annotations.NotNull
    com.englishhub.utils.AudioPlayer p0) {
    }
    
    @java.lang.Override
    public void onViewCreated(@org.jetbrains.annotations.NotNull
    android.view.View view, @org.jetbrains.annotations.Nullable
    android.os.Bundle savedInstanceState) {
    }
}