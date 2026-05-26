package com.example.dangerdetector.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class DetectionResultDao_Impl implements DetectionResultDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ImageMetadataEntity> __insertionAdapterOfImageMetadataEntity;

  private final EntityInsertionAdapter<DetectionResultEntity> __insertionAdapterOfDetectionResultEntity;

  private final SharedSQLiteStatement __preparedStmtOfDelete;

  public DetectionResultDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfImageMetadataEntity = new EntityInsertionAdapter<ImageMetadataEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `image_metadata` (`id`,`width`,`height`,`format`,`sourceType`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ImageMetadataEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getWidth());
        statement.bindLong(3, entity.getHeight());
        statement.bindString(4, entity.getFormat());
        statement.bindString(5, entity.getSourceType());
      }
    };
    this.__insertionAdapterOfDetectionResultEntity = new EntityInsertionAdapter<DetectionResultEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `detection_results` (`id`,`imagePath`,`resultLabel`,`confidence`,`createdAt`,`processingTimeMs`,`metadataId`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DetectionResultEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getImagePath());
        statement.bindString(3, entity.getResultLabel());
        statement.bindDouble(4, entity.getConfidence());
        statement.bindLong(5, entity.getCreatedAt());
        statement.bindLong(6, entity.getProcessingTimeMs());
        if (entity.getMetadataId() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getMetadataId());
        }
      }
    };
    this.__preparedStmtOfDelete = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM detection_results WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertMetadata(final ImageMetadataEntity entity,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfImageMetadataEntity.insertAndReturnId(entity);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insert(final DetectionResultEntity entity,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfDetectionResultEntity.insertAndReturnId(entity);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final int id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDelete.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDelete.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<DetectionWithMetadata>> getAll() {
    final String _sql = "SELECT * FROM detection_results ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"image_metadata",
        "detection_results"}, new Callable<List<DetectionWithMetadata>>() {
      @Override
      @NonNull
      public List<DetectionWithMetadata> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "imagePath");
            final int _cursorIndexOfResultLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "resultLabel");
            final int _cursorIndexOfConfidence = CursorUtil.getColumnIndexOrThrow(_cursor, "confidence");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final int _cursorIndexOfProcessingTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "processingTimeMs");
            final int _cursorIndexOfMetadataId = CursorUtil.getColumnIndexOrThrow(_cursor, "metadataId");
            final LongSparseArray<ImageMetadataEntity> _collectionMetadata = new LongSparseArray<ImageMetadataEntity>();
            while (_cursor.moveToNext()) {
              final Long _tmpKey;
              if (_cursor.isNull(_cursorIndexOfMetadataId)) {
                _tmpKey = null;
              } else {
                _tmpKey = _cursor.getLong(_cursorIndexOfMetadataId);
              }
              if (_tmpKey != null) {
                _collectionMetadata.put(_tmpKey, null);
              }
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipimageMetadataAscomExampleDangerdetectorDataLocalImageMetadataEntity(_collectionMetadata);
            final List<DetectionWithMetadata> _result = new ArrayList<DetectionWithMetadata>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final DetectionWithMetadata _item;
              final DetectionResultEntity _tmpResult;
              final int _tmpId;
              _tmpId = _cursor.getInt(_cursorIndexOfId);
              final String _tmpImagePath;
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
              final String _tmpResultLabel;
              _tmpResultLabel = _cursor.getString(_cursorIndexOfResultLabel);
              final float _tmpConfidence;
              _tmpConfidence = _cursor.getFloat(_cursorIndexOfConfidence);
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpProcessingTimeMs;
              _tmpProcessingTimeMs = _cursor.getLong(_cursorIndexOfProcessingTimeMs);
              final Integer _tmpMetadataId;
              if (_cursor.isNull(_cursorIndexOfMetadataId)) {
                _tmpMetadataId = null;
              } else {
                _tmpMetadataId = _cursor.getInt(_cursorIndexOfMetadataId);
              }
              _tmpResult = new DetectionResultEntity(_tmpId,_tmpImagePath,_tmpResultLabel,_tmpConfidence,_tmpCreatedAt,_tmpProcessingTimeMs,_tmpMetadataId);
              final ImageMetadataEntity _tmpMetadata;
              final Long _tmpKey_1;
              if (_cursor.isNull(_cursorIndexOfMetadataId)) {
                _tmpKey_1 = null;
              } else {
                _tmpKey_1 = _cursor.getLong(_cursorIndexOfMetadataId);
              }
              if (_tmpKey_1 != null) {
                _tmpMetadata = _collectionMetadata.get(_tmpKey_1);
              } else {
                _tmpMetadata = null;
              }
              _item = new DetectionWithMetadata(_tmpResult,_tmpMetadata);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getById(final int id,
      final Continuation<? super DetectionWithMetadata> $completion) {
    final String _sql = "SELECT * FROM detection_results WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, true, _cancellationSignal, new Callable<DetectionWithMetadata>() {
      @Override
      @Nullable
      public DetectionWithMetadata call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "imagePath");
            final int _cursorIndexOfResultLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "resultLabel");
            final int _cursorIndexOfConfidence = CursorUtil.getColumnIndexOrThrow(_cursor, "confidence");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final int _cursorIndexOfProcessingTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "processingTimeMs");
            final int _cursorIndexOfMetadataId = CursorUtil.getColumnIndexOrThrow(_cursor, "metadataId");
            final LongSparseArray<ImageMetadataEntity> _collectionMetadata = new LongSparseArray<ImageMetadataEntity>();
            while (_cursor.moveToNext()) {
              final Long _tmpKey;
              if (_cursor.isNull(_cursorIndexOfMetadataId)) {
                _tmpKey = null;
              } else {
                _tmpKey = _cursor.getLong(_cursorIndexOfMetadataId);
              }
              if (_tmpKey != null) {
                _collectionMetadata.put(_tmpKey, null);
              }
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipimageMetadataAscomExampleDangerdetectorDataLocalImageMetadataEntity(_collectionMetadata);
            final DetectionWithMetadata _result;
            if (_cursor.moveToFirst()) {
              final DetectionResultEntity _tmpResult;
              final int _tmpId;
              _tmpId = _cursor.getInt(_cursorIndexOfId);
              final String _tmpImagePath;
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
              final String _tmpResultLabel;
              _tmpResultLabel = _cursor.getString(_cursorIndexOfResultLabel);
              final float _tmpConfidence;
              _tmpConfidence = _cursor.getFloat(_cursorIndexOfConfidence);
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              final long _tmpProcessingTimeMs;
              _tmpProcessingTimeMs = _cursor.getLong(_cursorIndexOfProcessingTimeMs);
              final Integer _tmpMetadataId;
              if (_cursor.isNull(_cursorIndexOfMetadataId)) {
                _tmpMetadataId = null;
              } else {
                _tmpMetadataId = _cursor.getInt(_cursorIndexOfMetadataId);
              }
              _tmpResult = new DetectionResultEntity(_tmpId,_tmpImagePath,_tmpResultLabel,_tmpConfidence,_tmpCreatedAt,_tmpProcessingTimeMs,_tmpMetadataId);
              final ImageMetadataEntity _tmpMetadata;
              final Long _tmpKey_1;
              if (_cursor.isNull(_cursorIndexOfMetadataId)) {
                _tmpKey_1 = null;
              } else {
                _tmpKey_1 = _cursor.getLong(_cursorIndexOfMetadataId);
              }
              if (_tmpKey_1 != null) {
                _tmpMetadata = _collectionMetadata.get(_tmpKey_1);
              } else {
                _tmpMetadata = null;
              }
              _result = new DetectionWithMetadata(_tmpResult,_tmpMetadata);
            } else {
              _result = null;
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
            _statement.release();
          }
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }

  private void __fetchRelationshipimageMetadataAscomExampleDangerdetectorDataLocalImageMetadataEntity(
      @NonNull final LongSparseArray<ImageMetadataEntity> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, false, (map) -> {
        __fetchRelationshipimageMetadataAscomExampleDangerdetectorDataLocalImageMetadataEntity(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`width`,`height`,`format`,`sourceType` FROM `image_metadata` WHERE `id` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final Cursor _cursor = DBUtil.query(__db, _stmt, false, null);
    try {
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "id");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfWidth = 1;
      final int _cursorIndexOfHeight = 2;
      final int _cursorIndexOfFormat = 3;
      final int _cursorIndexOfSourceType = 4;
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_itemKeyIndex);
        if (_map.containsKey(_tmpKey)) {
          final ImageMetadataEntity _item_1;
          final int _tmpId;
          _tmpId = _cursor.getInt(_cursorIndexOfId);
          final int _tmpWidth;
          _tmpWidth = _cursor.getInt(_cursorIndexOfWidth);
          final int _tmpHeight;
          _tmpHeight = _cursor.getInt(_cursorIndexOfHeight);
          final String _tmpFormat;
          _tmpFormat = _cursor.getString(_cursorIndexOfFormat);
          final String _tmpSourceType;
          _tmpSourceType = _cursor.getString(_cursorIndexOfSourceType);
          _item_1 = new ImageMetadataEntity(_tmpId,_tmpWidth,_tmpHeight,_tmpFormat,_tmpSourceType);
          _map.put(_tmpKey, _item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }
}
