package com.englishhub.ui.fragment;

import com.englishhub.utils.AudioPlayer;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class VocabularyFragment_MembersInjector implements MembersInjector<VocabularyFragment> {
  private final Provider<AudioPlayer> audioPlayerProvider;

  public VocabularyFragment_MembersInjector(Provider<AudioPlayer> audioPlayerProvider) {
    this.audioPlayerProvider = audioPlayerProvider;
  }

  public static MembersInjector<VocabularyFragment> create(
      Provider<AudioPlayer> audioPlayerProvider) {
    return new VocabularyFragment_MembersInjector(audioPlayerProvider);
  }

  @Override
  public void injectMembers(VocabularyFragment instance) {
    injectAudioPlayer(instance, audioPlayerProvider.get());
  }

  @InjectedFieldSignature("com.englishhub.ui.fragment.VocabularyFragment.audioPlayer")
  public static void injectAudioPlayer(VocabularyFragment instance, AudioPlayer audioPlayer) {
    instance.audioPlayer = audioPlayer;
  }
}
