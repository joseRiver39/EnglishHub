package com.englishhub.ui.viewmodel;

import com.englishhub.repository.UserRepository;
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
public final class CommunityViewModel_Factory implements Factory<CommunityViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  public CommunityViewModel_Factory(Provider<UserRepository> userRepositoryProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public CommunityViewModel get() {
    return newInstance(userRepositoryProvider.get());
  }

  public static CommunityViewModel_Factory create(Provider<UserRepository> userRepositoryProvider) {
    return new CommunityViewModel_Factory(userRepositoryProvider);
  }

  public static CommunityViewModel newInstance(UserRepository userRepository) {
    return new CommunityViewModel(userRepository);
  }
}
