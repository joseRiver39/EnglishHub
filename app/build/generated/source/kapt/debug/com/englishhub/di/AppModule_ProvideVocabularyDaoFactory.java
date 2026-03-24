package com.englishhub.di;

import com.englishhub.data.local.AppDatabase;
import com.englishhub.data.local.dao.VocabularyDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideVocabularyDaoFactory implements Factory<VocabularyDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideVocabularyDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public VocabularyDao get() {
    return provideVocabularyDao(dbProvider.get());
  }

  public static AppModule_ProvideVocabularyDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideVocabularyDaoFactory(dbProvider);
  }

  public static VocabularyDao provideVocabularyDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideVocabularyDao(db));
  }
}
