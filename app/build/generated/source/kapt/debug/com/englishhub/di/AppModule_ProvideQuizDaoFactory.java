package com.englishhub.di;

import com.englishhub.data.local.AppDatabase;
import com.englishhub.data.local.dao.QuizDao;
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
public final class AppModule_ProvideQuizDaoFactory implements Factory<QuizDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideQuizDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public QuizDao get() {
    return provideQuizDao(dbProvider.get());
  }

  public static AppModule_ProvideQuizDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideQuizDaoFactory(dbProvider);
  }

  public static QuizDao provideQuizDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideQuizDao(db));
  }
}
