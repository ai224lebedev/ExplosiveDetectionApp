package com.example.dangerdetector.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile DetectionResultDao _detectionResultDao;

  private volatile AppSettingsDao _appSettingsDao;

  private volatile ModelInfoDao _modelInfoDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `detection_results` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `imagePath` TEXT NOT NULL, `resultLabel` TEXT NOT NULL, `confidence` REAL NOT NULL, `createdAt` INTEGER NOT NULL, `processingTimeMs` INTEGER NOT NULL, `metadataId` INTEGER, FOREIGN KEY(`metadataId`) REFERENCES `image_metadata`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_detection_results_metadataId` ON `detection_results` (`metadataId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `image_metadata` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `width` INTEGER NOT NULL, `height` INTEGER NOT NULL, `format` TEXT NOT NULL, `sourceType` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `app_settings` (`id` INTEGER NOT NULL, `confidenceThreshold` REAL NOT NULL, `isSoundEnabled` INTEGER NOT NULL, `isFirstLaunch` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `model_info` (`id` INTEGER NOT NULL, `modelName` TEXT NOT NULL, `modelVersion` TEXT NOT NULL, `lastUpdated` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a728a4dd80329e7989362fc4f757fc73')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `detection_results`");
        db.execSQL("DROP TABLE IF EXISTS `image_metadata`");
        db.execSQL("DROP TABLE IF EXISTS `app_settings`");
        db.execSQL("DROP TABLE IF EXISTS `model_info`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsDetectionResults = new HashMap<String, TableInfo.Column>(7);
        _columnsDetectionResults.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetectionResults.put("imagePath", new TableInfo.Column("imagePath", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetectionResults.put("resultLabel", new TableInfo.Column("resultLabel", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetectionResults.put("confidence", new TableInfo.Column("confidence", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetectionResults.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetectionResults.put("processingTimeMs", new TableInfo.Column("processingTimeMs", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetectionResults.put("metadataId", new TableInfo.Column("metadataId", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDetectionResults = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysDetectionResults.add(new TableInfo.ForeignKey("image_metadata", "CASCADE", "NO ACTION", Arrays.asList("metadataId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesDetectionResults = new HashSet<TableInfo.Index>(1);
        _indicesDetectionResults.add(new TableInfo.Index("index_detection_results_metadataId", false, Arrays.asList("metadataId"), Arrays.asList("ASC")));
        final TableInfo _infoDetectionResults = new TableInfo("detection_results", _columnsDetectionResults, _foreignKeysDetectionResults, _indicesDetectionResults);
        final TableInfo _existingDetectionResults = TableInfo.read(db, "detection_results");
        if (!_infoDetectionResults.equals(_existingDetectionResults)) {
          return new RoomOpenHelper.ValidationResult(false, "detection_results(com.example.dangerdetector.data.local.DetectionResultEntity).\n"
                  + " Expected:\n" + _infoDetectionResults + "\n"
                  + " Found:\n" + _existingDetectionResults);
        }
        final HashMap<String, TableInfo.Column> _columnsImageMetadata = new HashMap<String, TableInfo.Column>(5);
        _columnsImageMetadata.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsImageMetadata.put("width", new TableInfo.Column("width", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsImageMetadata.put("height", new TableInfo.Column("height", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsImageMetadata.put("format", new TableInfo.Column("format", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsImageMetadata.put("sourceType", new TableInfo.Column("sourceType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysImageMetadata = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesImageMetadata = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoImageMetadata = new TableInfo("image_metadata", _columnsImageMetadata, _foreignKeysImageMetadata, _indicesImageMetadata);
        final TableInfo _existingImageMetadata = TableInfo.read(db, "image_metadata");
        if (!_infoImageMetadata.equals(_existingImageMetadata)) {
          return new RoomOpenHelper.ValidationResult(false, "image_metadata(com.example.dangerdetector.data.local.ImageMetadataEntity).\n"
                  + " Expected:\n" + _infoImageMetadata + "\n"
                  + " Found:\n" + _existingImageMetadata);
        }
        final HashMap<String, TableInfo.Column> _columnsAppSettings = new HashMap<String, TableInfo.Column>(4);
        _columnsAppSettings.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("confidenceThreshold", new TableInfo.Column("confidenceThreshold", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("isSoundEnabled", new TableInfo.Column("isSoundEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAppSettings.put("isFirstLaunch", new TableInfo.Column("isFirstLaunch", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAppSettings = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAppSettings = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAppSettings = new TableInfo("app_settings", _columnsAppSettings, _foreignKeysAppSettings, _indicesAppSettings);
        final TableInfo _existingAppSettings = TableInfo.read(db, "app_settings");
        if (!_infoAppSettings.equals(_existingAppSettings)) {
          return new RoomOpenHelper.ValidationResult(false, "app_settings(com.example.dangerdetector.data.local.AppSettingsEntity).\n"
                  + " Expected:\n" + _infoAppSettings + "\n"
                  + " Found:\n" + _existingAppSettings);
        }
        final HashMap<String, TableInfo.Column> _columnsModelInfo = new HashMap<String, TableInfo.Column>(4);
        _columnsModelInfo.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsModelInfo.put("modelName", new TableInfo.Column("modelName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsModelInfo.put("modelVersion", new TableInfo.Column("modelVersion", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsModelInfo.put("lastUpdated", new TableInfo.Column("lastUpdated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysModelInfo = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesModelInfo = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoModelInfo = new TableInfo("model_info", _columnsModelInfo, _foreignKeysModelInfo, _indicesModelInfo);
        final TableInfo _existingModelInfo = TableInfo.read(db, "model_info");
        if (!_infoModelInfo.equals(_existingModelInfo)) {
          return new RoomOpenHelper.ValidationResult(false, "model_info(com.example.dangerdetector.data.local.ModelInfoEntity).\n"
                  + " Expected:\n" + _infoModelInfo + "\n"
                  + " Found:\n" + _existingModelInfo);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "a728a4dd80329e7989362fc4f757fc73", "b807c70197ddcf923dcd3f45554f3972");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "detection_results","image_metadata","app_settings","model_info");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `detection_results`");
      _db.execSQL("DELETE FROM `image_metadata`");
      _db.execSQL("DELETE FROM `app_settings`");
      _db.execSQL("DELETE FROM `model_info`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(DetectionResultDao.class, DetectionResultDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(AppSettingsDao.class, AppSettingsDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ModelInfoDao.class, ModelInfoDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public DetectionResultDao detectionResultDao() {
    if (_detectionResultDao != null) {
      return _detectionResultDao;
    } else {
      synchronized(this) {
        if(_detectionResultDao == null) {
          _detectionResultDao = new DetectionResultDao_Impl(this);
        }
        return _detectionResultDao;
      }
    }
  }

  @Override
  public AppSettingsDao appSettingsDao() {
    if (_appSettingsDao != null) {
      return _appSettingsDao;
    } else {
      synchronized(this) {
        if(_appSettingsDao == null) {
          _appSettingsDao = new AppSettingsDao_Impl(this);
        }
        return _appSettingsDao;
      }
    }
  }

  @Override
  public ModelInfoDao modelInfoDao() {
    if (_modelInfoDao != null) {
      return _modelInfoDao;
    } else {
      synchronized(this) {
        if(_modelInfoDao == null) {
          _modelInfoDao = new ModelInfoDao_Impl(this);
        }
        return _modelInfoDao;
      }
    }
  }
}
