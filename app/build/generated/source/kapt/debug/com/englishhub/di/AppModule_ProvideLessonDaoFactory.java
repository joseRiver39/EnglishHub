package com.englishhub.di;

import com.englishhub.data.local.AppDatabase;
import com.englishhub.data.local.dao.LessonDao;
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
public final class AppModule_ProvideLessonDaoFactory implements Factory<LessonDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideLessonDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public LessonDao get() {
    return provideLessonDao(dbProvider.get());
  }

  public static AppModule_ProvideLessonDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideLessonDaoFactory(dbProvider);
  }

  public static LessonDao provideLessonDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideLessonDao(db));
  }
}
