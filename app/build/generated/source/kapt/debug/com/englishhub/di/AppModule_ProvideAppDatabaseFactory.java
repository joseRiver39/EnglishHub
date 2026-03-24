package com.englishhub.di;

import android.content.Context;
import com.englishhub.data.local.AppDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class AppModule_ProvideAppDatabaseFactory implements Factory<AppDatabase> {
  private final Provider<Context> contextProvider;

  private final Provider<AppDatabase> providerProvider;

  public AppModule_ProvideAppDatabaseFactory(Provider<Context> contextProvider,
      Provider<AppDatabase> providerProvider) {
    this.contextProvider = contextProvider;
    this.providerProvider = providerProvider;
  }

  @Override
  public AppDatabase get() {
    return provideAppDatabase(contextProvider.get(), providerProvider);
  }

  public static AppModule_ProvideAppDatabaseFactory create(Provider<Context> contextProvider,
      Provider<AppDatabase> providerProvider) {
    return new AppModule_ProvideAppDatabaseFactory(contextProvider, providerProvider);
  }

  public static AppDatabase provideAppDatabase(Context context, Provider<AppDatabase> provider) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideAppDatabase(context, provider));
  }
}
