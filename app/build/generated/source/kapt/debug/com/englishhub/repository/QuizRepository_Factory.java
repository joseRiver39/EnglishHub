package com.englishhub.repository;

import com.englishhub.data.local.dao.QuizDao;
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
public final class QuizRepository_Factory implements Factory<QuizRepository> {
  private final Provider<QuizDao> quizDaoProvider;

  public QuizRepository_Factory(Provider<QuizDao> quizDaoProvider) {
    this.quizDaoProvider = quizDaoProvider;
  }

  @Override
  public QuizRepository get() {
    return newInstance(quizDaoProvider.get());
  }

  public static QuizRepository_Factory create(Provider<QuizDao> quizDaoProvider) {
    return new QuizRepository_Factory(quizDaoProvider);
  }

  public static QuizRepository newInstance(QuizDao quizDao) {
    return new QuizRepository(quizDao);
  }
}
