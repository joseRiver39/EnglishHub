package com.englishhub.data.local.dao;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.englishhub.data.local.entity.Question;
import com.englishhub.data.local.entity.Quiz;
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
public final class QuizDao_Impl implements QuizDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Quiz> __insertionAdapterOfQuiz;

  private final EntityInsertionAdapter<Question> __insertionAdapterOfQuestion;

  public QuizDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfQuiz = new EntityInsertionAdapter<Quiz>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `quizzes` (`id`,`titulo`,`nivel`,`numPreguntas`) VALUES (?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Quiz value) {
        if (value.getId() == null) {
          stmt.bindNull(1);
        } else {
          stmt.bindString(1, value.getId());
        }
        if (value.getTitulo() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getTitulo());
        }
        if (value.getNivel() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getNivel());
        }
        stmt.bindLong(4, value.getNumPreguntas());
      }
    };
    this.__insertionAdapterOfQuestion = new EntityInsertionAdapter<Question>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `questions` (`id`,`quizId`,`tipo`,`contenidoEs`,`opciones`,`respuestaCorrecta`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, Question value) {
        if (value.getId() == null) {
          stmt.bindNull(1);
        } else {
          stmt.bindString(1, value.getId());
        }
        if (value.getQuizId() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getQuizId());
        }
        if (value.getTipo() == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, value.getTipo());
        }
        if (value.getContenidoEs() == null) {
          stmt.bindNull(4);
        } else {
          stmt.bindString(4, value.getContenidoEs());
        }
        if (value.getOpciones() == null) {
          stmt.bindNull(5);
        } else {
          stmt.bindString(5, value.getOpciones());
        }
        if (value.getRespuestaCorrecta() == null) {
          stmt.bindNull(6);
        } else {
          stmt.bindString(6, value.getRespuestaCorrecta());
        }
      }
    };
  }

  @Override
  public void insertQuizzes(final List<Quiz> quizzes) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfQuiz.insert(quizzes);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertQuestions(final List<Question> questions) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfQuestion.insert(questions);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public Flow<List<Quiz>> getQuizzesByNivel(final String nivelParam) {
    final String _sql = "SELECT * FROM quizzes WHERE nivel = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (nivelParam == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, nivelParam);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[]{"quizzes"}, new Callable<List<Quiz>>() {
      @Override
      public List<Quiz> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitulo = CursorUtil.getColumnIndexOrThrow(_cursor, "titulo");
          final int _cursorIndexOfNivel = CursorUtil.getColumnIndexOrThrow(_cursor, "nivel");
          final int _cursorIndexOfNumPreguntas = CursorUtil.getColumnIndexOrThrow(_cursor, "numPreguntas");
          final List<Quiz> _result = new ArrayList<Quiz>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final Quiz _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpTitulo;
            if (_cursor.isNull(_cursorIndexOfTitulo)) {
              _tmpTitulo = null;
            } else {
              _tmpTitulo = _cursor.getString(_cursorIndexOfTitulo);
            }
            final String _tmpNivel;
            if (_cursor.isNull(_cursorIndexOfNivel)) {
              _tmpNivel = null;
            } else {
              _tmpNivel = _cursor.getString(_cursorIndexOfNivel);
            }
            final int _tmpNumPreguntas;
            _tmpNumPreguntas = _cursor.getInt(_cursorIndexOfNumPreguntas);
            _item = new Quiz(_tmpId,_tmpTitulo,_tmpNivel,_tmpNumPreguntas);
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
  public List<Question> getQuestionsForQuiz(final String quizId) {
    final String _sql = "SELECT * FROM questions WHERE quizId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (quizId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, quizId);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfQuizId = CursorUtil.getColumnIndexOrThrow(_cursor, "quizId");
      final int _cursorIndexOfTipo = CursorUtil.getColumnIndexOrThrow(_cursor, "tipo");
      final int _cursorIndexOfContenidoEs = CursorUtil.getColumnIndexOrThrow(_cursor, "contenidoEs");
      final int _cursorIndexOfOpciones = CursorUtil.getColumnIndexOrThrow(_cursor, "opciones");
      final int _cursorIndexOfRespuestaCorrecta = CursorUtil.getColumnIndexOrThrow(_cursor, "respuestaCorrecta");
      final List<Question> _result = new ArrayList<Question>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final Question _item;
        final String _tmpId;
        if (_cursor.isNull(_cursorIndexOfId)) {
          _tmpId = null;
        } else {
          _tmpId = _cursor.getString(_cursorIndexOfId);
        }
        final String _tmpQuizId;
        if (_cursor.isNull(_cursorIndexOfQuizId)) {
          _tmpQuizId = null;
        } else {
          _tmpQuizId = _cursor.getString(_cursorIndexOfQuizId);
        }
        final String _tmpTipo;
        if (_cursor.isNull(_cursorIndexOfTipo)) {
          _tmpTipo = null;
        } else {
          _tmpTipo = _cursor.getString(_cursorIndexOfTipo);
        }
        final String _tmpContenidoEs;
        if (_cursor.isNull(_cursorIndexOfContenidoEs)) {
          _tmpContenidoEs = null;
        } else {
          _tmpContenidoEs = _cursor.getString(_cursorIndexOfContenidoEs);
        }
        final String _tmpOpciones;
        if (_cursor.isNull(_cursorIndexOfOpciones)) {
          _tmpOpciones = null;
        } else {
          _tmpOpciones = _cursor.getString(_cursorIndexOfOpciones);
        }
        final String _tmpRespuestaCorrecta;
        if (_cursor.isNull(_cursorIndexOfRespuestaCorrecta)) {
          _tmpRespuestaCorrecta = null;
        } else {
          _tmpRespuestaCorrecta = _cursor.getString(_cursorIndexOfRespuestaCorrecta);
        }
        _item = new Question(_tmpId,_tmpQuizId,_tmpTipo,_tmpContenidoEs,_tmpOpciones,_tmpRespuestaCorrecta);
        _result.add(_item);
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
