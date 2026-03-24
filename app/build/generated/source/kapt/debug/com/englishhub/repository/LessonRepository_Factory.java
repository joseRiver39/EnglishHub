package com.englishhub.repository;

import com.englishhub.data.local.dao.LessonDao;
import com.englishhub.data.local.dao.UserDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class LessonRepository_Factory implements Factory<LessonRepository> {
  private final Provider<LessonDao> lessonDaoProvider;

  private final Provider<UserDao> userDaoProvider;

  public LessonRepository_Factory(Provider<LessonDao> lessonDaoProvider,
      Provider<UserDao> userDaoProvider) {
    this.lessonDaoProvider = lessonDaoProvider;
    this.userDaoProvider = userDaoProvider;
  }

  @Override
  public LessonRepository get() {
    return newInstance(lessonDaoProvider.get(), userDaoProvider.get());
  }

  public static LessonRepository_Factory create(Provider<LessonDao> lessonDaoProvider,
      Provider<UserDao> userDaoProvider) {
    return new LessonRepository_Factory(lessonDaoProvider, userDaoProvider);
  }

  public static LessonRepository newInstance(LessonDao lessonDao, UserDao userDao) {
    return new LessonRepository(lessonDao, userDao);
  }
}
