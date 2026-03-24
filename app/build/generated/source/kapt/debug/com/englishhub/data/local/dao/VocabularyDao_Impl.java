package com.englishhub.data.local.dao;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.englishhub.data.local.entity.Vocabulary;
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
public final class VocabularyDao_Impl implements VocabularyDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Vocabulary> __insertionAdapterOfVocabulary;

  private final SharedSQLiteStatement __preparedStmtOfUpdateAprendida;

  public VocabularyDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfVocabulary = new EntityInsertionAdapter<Vocabulary>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `vocabulary` (`id`,`palabraEn`,`palabraEs`,`pronunciacionUrl`,`categoria`,`nivel`,`aprendida`,`nivelRepeticion`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Vocabulary value) {
        if (value.getId() == null) {
          stmt.bindNull(1);
        } else {
          stmt.bindString(1, value.getId());
        }
        if (value.getPalabraEn() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getPalabraEn());
        }
        if (value.getPalabraEs() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getPalabraEs());
        }
        if (value.getPronunciacionUrl() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getPronunciacionUrl());
        }
        if (value.getCategoria() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getCategoria());
        }
        if (value.getNivel() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getNivel());
        }
        final int _tmp = value.getAprendida() ? 1 : 0;
        stmt.bindLong(7, _tmp);
        stmt.bindLong(8, value.getNivelRepeticion());
      }
    };
    this.__preparedStmtOfUpdateAprendida = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "UPDATE vocabulary SET aprendida = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public void insertVocabulary(final List<Vocabulary> vocabulary) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfVocabulary.insert(vocabulary);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateAprendida(final String id, final boolean aprendida) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateAprendida.acquire();
    int _argIndex = 1;
    final int _tmp = aprendida ? 1 : 0;
    _stmt.bindLong(_argIndex, _tmp);
    _argIndex = 2;
    if (id == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, id);
    }
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
      __preparedStmtOfUpdateAprendida.release(_stmt);
    }
  }

  @Override
  public Flow<List<Vocabulary>> getAllVocabulary() {
    final String _sql = "SELECT * FROM vocabulary";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"vocabulary"}, new Callable<List<Vocabulary>>() {
      @Override
      public List<Vocabulary> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPalabraEn = CursorUtil.getColumnIndexOrThrow(_cursor, "palabraEn");
          final int _cursorIndexOfPalabraEs = CursorUtil.getColumnIndexOrThrow(_cursor, "palabraEs");
          final int _cursorIndexOfPronunciacionUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "pronunciacionUrl");
          final int _cursorIndexOfCategoria = CursorUtil.getColumnIndexOrThrow(_cursor, "categoria");
          final int _cursorIndexOfNivel = CursorUtil.getColumnIndexOrThrow(_cursor, "nivel");
          final int _cursorIndexOfAprendida = CursorUtil.getColumnIndexOrThrow(_cursor, "aprendida");
          final int _cursorIndexOfNivelRepeticion = CursorUtil.getColumnIndexOrThrow(_cursor, "nivelRepeticion");
          final List<Vocabulary> _result = new ArrayList<Vocabulary>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final Vocabulary _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpPalabraEn;
            if (_cursor.isNull(_cursorIndexOfPalabraEn)) {
              _tmpPalabraEn = null;
            } else {
              _tmpPalabraEn = _cursor.getString(_cursorIndexOfPalabraEn);
            }
            final String _tmpPalabraEs;
            if (_cursor.isNull(_cursorIndexOfPalabraEs)) {
              _tmpPalabraEs = null;
            } else {
              _tmpPalabraEs = _cursor.getString(_cursorIndexOfPalabraEs);
            }
            final String _tmpPronunciacionUrl;
            if (_cursor.isNull(_cursorIndexOfPronunciacionUrl)) {
              _tmpPronunciacionUrl = null;
            } else {
              _tmpPronunciacionUrl = _cursor.getString(_cursorIndexOfPronunciacionUrl);
            }
            final String _tmpCategoria;
            if (_cursor.isNull(_cursorIndexOfCategoria)) {
              _tmpCategoria = null;
            } else {
              _tmpCategoria = _cursor.getString(_cursorIndexOfCategoria);
            }
            final String _tmpNivel;
            if (_cursor.isNull(_cursorIndexOfNivel)) {
              _tmpNivel = null;
            } else {
              _tmpNivel = _cursor.getString(_cursorIndexOfNivel);
            }
            final boolean _tmpAprendida;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfAprendida);
            _tmpAprendida = _tmp != 0;
            final int _tmpNivelRepeticion;
            _tmpNivelRepeticion = _cursor.getInt(_cursorIndexOfNivelRepeticion);
            _item = new Vocabulary(_tmpId,_tmpPalabraEn,_tmpPalabraEs,_tmpPronunciacionUrl,_tmpCategoria,_tmpNivel,_tmpAprendida,_tmpNivelRepeticion);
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
  public Flow<List<Vocabulary>> getVocabularyByCategoria(final String categoriaParam) {
    final String _sql = "SELECT * FROM vocabulary WHERE categoria = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (categoriaParam == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, categoriaParam);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[]{"vocabulary"}, new Callable<List<Vocabulary>>() {
      @Override
      public List<Vocabulary> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPalabraEn = CursorUtil.getColumnIndexOrThrow(_cursor, "palabraEn");
          final int _cursorIndexOfPalabraEs = CursorUtil.getColumnIndexOrThrow(_cursor, "palabraEs");
          final int _cursorIndexOfPronunciacionUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "pronunciacionUrl");
          final int _cursorIndexOfCategoria = CursorUtil.getColumnIndexOrThrow(_cursor, "categoria");
          final int _cursorIndexOfNivel = CursorUtil.getColumnIndexOrThrow(_cursor, "nivel");
          final int _cursorIndexOfAprendida = CursorUtil.getColumnIndexOrThrow(_cursor, "aprendida");
          final int _cursorIndexOfNivelRepeticion = CursorUtil.getColumnIndexOrThrow(_cursor, "nivelRepeticion");
          final List<Vocabulary> _result = new ArrayList<Vocabulary>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final Vocabulary _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpPalabraEn;
            if (_cursor.isNull(_cursorIndexOfPalabraEn)) {
              _tmpPalabraEn = null;
            } else {
              _tmpPalabraEn = _cursor.getString(_cursorIndexOfPalabraEn);
            }
            final String _tmpPalabraEs;
            if (_cursor.isNull(_cursorIndexOfPalabraEs)) {
              _tmpPalabraEs = null;
            } else {
              _tmpPalabraEs = _cursor.getString(_cursorIndexOfPalabraEs);
            }
            final String _tmpPronunciacionUrl;
            if (_cursor.isNull(_cursorIndexOfPronunciacionUrl)) {
              _tmpPronunciacionUrl = null;
            } else {
              _tmpPronunciacionUrl = _cursor.getString(_cursorIndexOfPronunciacionUrl);
            }
            final String _tmpCategoria;
            if (_cursor.isNull(_cursorIndexOfCategoria)) {
              _tmpCategoria = null;
            } else {
              _tmpCategoria = _cursor.getString(_cursorIndexOfCategoria);
            }
            final String _tmpNivel;
            if (_cursor.isNull(_cursorIndexOfNivel)) {
              _tmpNivel = null;
            } else {
              _tmpNivel = _cursor.getString(_cursorIndexOfNivel);
            }
            final boolean _tmpAprendida;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfAprendida);
            _tmpAprendida = _tmp != 0;
            final int _tmpNivelRepeticion;
            _tmpNivelRepeticion = _cursor.getInt(_cursorIndexOfNivelRepeticion);
            _item = new Vocabulary(_tmpId,_tmpPalabraEn,_tmpPalabraEs,_tmpPronunciacionUrl,_tmpCategoria,_tmpNivel,_tmpAprendida,_tmpNivelRepeticion);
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

  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
