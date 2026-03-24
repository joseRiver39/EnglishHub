package com.englishhub.data.local.dao;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.englishhub.data.local.entity.Lesson;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class LessonDao_Impl implements LessonDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Lesson> __insertionAdapterOfLesson;

  public LessonDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfLesson = new EntityInsertionAdapter<Lesson>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `lessons` (`id`,`nivel`,`numero`,`titulo`,`contenidoHtml`,`duracionMinutos`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Lesson value) {
        if (value.getId() == null) {
          stmt.bindNull(1);
        } else {
          stmt.bindString(1, value.getId());
        }
        if (value.getNivel() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getNivel());
        }
        stmt.bindLong(3, value.getNumero());
        if (value.getTitulo() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getTitulo());
        }
        if (value.getContenidoHtml() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getContenidoHtml());
        }
        stmt.bindLong(6, value.getDuracionMinutos());
      }
    };
  }

  @Override
  public void insertLessons(final List<Lesson> lessons) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfLesson.insert(lessons);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public Flow<List<Lesson>> getLessonsByNivel(final String nivelParam) {
    final String _sql = "SELECT * FROM lessons WHERE nivel = ? ORDER BY numero ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (nivelParam == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, nivelParam);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[]{"lessons"}, new Callable<List<Lesson>>() {
      @Override
      public List<Lesson> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNivel = CursorUtil.getColumnIndexOrThrow(_cursor, "nivel");
          final int _cursorIndexOfNumero = CursorUtil.getColumnIndexOrThrow(_cursor, "numero");
          final int _cursorIndexOfTitulo = CursorUtil.getColumnIndexOrThrow(_cursor, "titulo");
          final int _cursorIndexOfContenidoHtml = CursorUtil.getColumnIndexOrThrow(_cursor, "contenidoHtml");
          final int _cursorIndexOfDuracionMinutos = CursorUtil.getColumnIndexOrThrow(_cursor, "duracionMinutos");
          final List<Lesson> _result = new ArrayList<Lesson>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final Lesson _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpNivel;
            if (_cursor.isNull(_cursorIndexOfNivel)) {
              _tmpNivel = null;
            } else {
              _tmpNivel = _cursor.getString(_cursorIndexOfNivel);
            }
            final int _tmpNumero;
            _tmpNumero = _cursor.getInt(_cursorIndexOfNumero);
            final String _tmpTitulo;
            if (_cursor.isNull(_cursorIndexOfTitulo)) {
              _tmpTitulo = null;
            } else {
              _tmpTitulo = _cursor.getString(_cursorIndexOfTitulo);
            }
            final String _tmpContenidoHtml;
            if (_cursor.isNull(_cursorIndexOfContenidoHtml)) {
              _tmpContenidoHtml = null;
            } else {
              _tmpContenidoHtml = _cursor.getString(_cursorIndexOfContenidoHtml);
            }
            final int _tmpDuracionMinutos;
            _tmpDuracionMinutos = _cursor.getInt(_cursorIndexOfDuracionMinutos);
            _item = new Lesson(_tmpId,_tmpNivel,_tmpNumero,_tmpTitulo,_tmpContenidoHtml,_tmpDuracionMinutos);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Lesson getLessonById(final String lessonId) {
    final String _sql = "SELECT * FROM lessons WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (lessonId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, lessonId);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfNivel = CursorUtil.getColumnIndexOrThrow(_cursor, "nivel");
      final int _cursorIndexOfNumero = CursorUtil.getColumnIndexOrThrow(_cursor, "numero");
      final int _cursorIndexOfTitulo = CursorUtil.getColumnIndexOrThrow(_cursor, "titulo");
      final int _cursorIndexOfContenidoHtml = CursorUtil.getColumnIndexOrThrow(_cursor, "contenidoHtml");
      final int _cursorIndexOfDuracionMinutos = CursorUtil.getColumnIndexOrThrow(_cursor, "duracionMinutos");
      final Lesson _result;
      if(_cursor.moveToFirst()) {
        final String _tmpId;
        if (_cursor.isNull(_cursorIndexOfId)) {
          _tmpId = null;
        } else {
          _tmpId = _cursor.getString(_cursorIndexOfId);
        }
        final String _tmpNivel;
        if (_cursor.isNull(_cursorIndexOfNivel)) {
          _tmpNivel = null;
        } else {
          _tmpNivel = _cursor.getString(_cursorIndexOfNivel);
        }
        final int _tmpNumero;
        _tmpNumero = _cursor.getInt(_cursorIndexOfNumero);
        final String _tmpTitulo;
        if (_cursor.isNull(_cursorIndexOfTitulo)) {
          _tmpTitulo = null;
        } else {
          _tmpTitulo = _cursor.getString(_cursorIndexOfTitulo);
        }
        final String _tmpContenidoHtml;
        if (_cursor.isNull(_cursorIndexOfContenidoHtml)) {
          _tmpContenidoHtml = null;
        } else {
          _tmpContenidoHtml = _cursor.getString(_cursorIndexOfContenidoHtml);
        }
        final int _tmpDuracionMinutos;
        _tmpDuracionMinutos = _cursor.getInt(_cursorIndexOfDuracionMinutos);
        _result = new Lesson(_tmpId,_tmpNivel,_tmpNumero,_tmpTitulo,_tmpContenidoHtml,_tmpDuracionMinutos);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
