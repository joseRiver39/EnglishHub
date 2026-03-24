package com.englishhub.di;

@dagger.Module
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0019\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0007J \u0010\b\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0015"}, d2 = {"Lcom/englishhub/di/AppModule;", "", "()V", "prepopulateDatabase", "", "db", "Lcom/englishhub/data/local/AppDatabase;", "(Lcom/englishhub/data/local/AppDatabase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "provideAppDatabase", "context", "Landroid/content/Context;", "provider", "Ljavax/inject/Provider;", "provideLessonDao", "Lcom/englishhub/data/local/dao/LessonDao;", "provideQuizDao", "Lcom/englishhub/data/local/dao/QuizDao;", "provideUserDao", "Lcom/englishhub/data/local/dao/UserDao;", "provideVocabularyDao", "Lcom/englishhub/data/local/dao/VocabularyDao;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class AppModule {
    @org.jetbrains.annotations.NotNull
    public static final com.englishhub.di.AppModule INSTANCE = null;
    
    private AppModule() {
        super();
    }
    
    @dagger.Provides
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public final com.englishhub.data.local.AppDatabase provideAppDatabase(@dagger.hilt.android.qualifiers.ApplicationContext
    @org.jetbrains.annotations.NotNull
    android.content.Context context, @org.jetbrains.annotations.NotNull
    javax.inject.Provider<com.englishhub.data.local.AppDatabase> provider) {
        return null;
    }
    
    private final java.lang.Object prepopulateDatabase(com.englishhub.data.local.AppDatabase db, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @dagger.Provides
    @org.jetbrains.annotations.NotNull
    public final com.englishhub.data.local.dao.UserDao provideUserDao(@org.jetbrains.annotations.NotNull
    com.englishhub.data.local.AppDatabase db) {
        return null;
    }
    
    @dagger.Provides
    @org.jetbrains.annotations.NotNull
    public final com.englishhub.data.local.dao.LessonDao provideLessonDao(@org.jetbrains.annotations.NotNull
    com.englishhub.data.local.AppDatabase db) {
        return null;
    }
    
    @dagger.Provides
    @org.jetbrains.annotations.NotNull
    public final com.englishhub.data.local.dao.VocabularyDao provideVocabularyDao(@org.jetbrains.annotations.NotNull
    com.englishhub.data.local.AppDatabase db) {
        return null;
    }
    
    @dagger.Provides
    @org.jetbrains.annotations.NotNull
    public final com.englishhub.data.local.dao.QuizDao provideQuizDao(@org.jetbrains.annotations.NotNull
    com.englishhub.data.local.AppDatabase db) {
        return null;
    }
}