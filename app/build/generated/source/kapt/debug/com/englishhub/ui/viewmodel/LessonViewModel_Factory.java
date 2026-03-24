package com.englishhub.ui.viewmodel;

import com.englishhub.repository.LessonRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class LessonViewModel_Factory implements Factory<LessonViewModel> {
  private final Provider<LessonRepository> lessonRepositoryProvider;

  public LessonViewModel_Factory(Provider<LessonRepository> lessonRepositoryProvider) {
    this.lessonRepositoryProvider = lessonRepositoryProvider;
  }

  @Override
  public LessonViewModel get() {
    return newInstance(lessonRepositoryProvider.get());
  }

  public static LessonViewModel_Factory create(
      Provider<LessonRepository> lessonRepositoryProvider) {
    return new LessonViewModel_Factory(lessonRepositoryProvider);
  }

  public static LessonViewModel newInstance(LessonRepository lessonRepository) {
    return new LessonViewModel(lessonRepository);
  }
}
