package com.englishhub.data.local.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\'J\u0018\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\u0006\u0010\u0007\u001a\u00020\bH\'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\'J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\'\u00a8\u0006\u000f"}, d2 = {"Lcom/englishhub/data/local/dao/UserDao;", "", "getAllUsersSync", "", "Lcom/englishhub/data/local/entity/User;", "getUserById", "Lkotlinx/coroutines/flow/Flow;", "userId", "", "insertUser", "", "user", "updatePuntos", "", "puntos", "app_debug"})
@androidx.room.Dao
public abstract interface UserDao {
    
    @androidx.room.Query(value = "SELECT * FROM users WHERE id = :userId")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<com.englishhub.data.local.entity.User> getUserById(@org.jetbrains.annotations.NotNull
    java.lang.String userId);
    
    @androidx.room.Insert(onConflict = 1)
    public abstract void insertUser(@org.jetbrains.annotations.NotNull
    com.englishhub.data.local.entity.User user);
    
    @androidx.room.Query(value = "SELECT * FROM users")
    @org.jetbrains.annotations.NotNull
    public abstract java.util.List<com.englishhub.data.local.entity.User> getAllUsersSync();
    
    @androidx.room.Query(value = "UPDATE users SET puntosTotales = puntosTotales + :puntos WHERE id = :userId")
    public abstract int updatePuntos(@org.jetbrains.annotations.NotNull
    java.lang.String userId, int puntos);
}