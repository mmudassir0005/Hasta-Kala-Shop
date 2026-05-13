package com.hastakala.shop.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.hastakala.shop.data.local.entity.InventoryStock;
import com.hastakala.shop.data.local.entity.SalesTransaction;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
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
public final class AppDao_Impl implements AppDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SalesTransaction> __insertionAdapterOfSalesTransaction;

  private final EntityInsertionAdapter<InventoryStock> __insertionAdapterOfInventoryStock;

  private final EntityDeletionOrUpdateAdapter<InventoryStock> __updateAdapterOfInventoryStock;

  public AppDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSalesTransaction = new EntityInsertionAdapter<SalesTransaction>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `sales_transactions` (`id`,`product_name`,`color_design`,`quantity`,`price_per_unit`,`total_amount`,`sale_date`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SalesTransaction entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getProductName());
        statement.bindString(3, entity.getColorDesign());
        statement.bindLong(4, entity.getQuantity());
        statement.bindDouble(5, entity.getPricePerUnit());
        statement.bindDouble(6, entity.getTotalAmount());
        statement.bindString(7, entity.getSaleDate());
        statement.bindLong(8, entity.getTimestamp());
      }
    };
    this.__insertionAdapterOfInventoryStock = new EntityInsertionAdapter<InventoryStock>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `inventory_stock` (`id`,`product_name`,`color_design`,`current_stock`,`alert_threshold`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final InventoryStock entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getProductName());
        statement.bindString(3, entity.getColorDesign());
        statement.bindLong(4, entity.getCurrentStock());
        statement.bindLong(5, entity.getAlertThreshold());
      }
    };
    this.__updateAdapterOfInventoryStock = new EntityDeletionOrUpdateAdapter<InventoryStock>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `inventory_stock` SET `id` = ?,`product_name` = ?,`color_design` = ?,`current_stock` = ?,`alert_threshold` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final InventoryStock entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getProductName());
        statement.bindString(3, entity.getColorDesign());
        statement.bindLong(4, entity.getCurrentStock());
        statement.bindLong(5, entity.getAlertThreshold());
        statement.bindLong(6, entity.getId());
      }
    };
  }

  @Override
  public Object insertSale(final SalesTransaction sale,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSalesTransaction.insert(sale);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertStock(final InventoryStock stock,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfInventoryStock.insert(stock);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateStock(final InventoryStock stock,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfInventoryStock.handle(stock);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<SalesTransaction>> getAllSales() {
    final String _sql = "SELECT * FROM sales_transactions ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"sales_transactions"}, new Callable<List<SalesTransaction>>() {
      @Override
      @NonNull
      public List<SalesTransaction> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "product_name");
          final int _cursorIndexOfColorDesign = CursorUtil.getColumnIndexOrThrow(_cursor, "color_design");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
          final int _cursorIndexOfPricePerUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "price_per_unit");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "total_amount");
          final int _cursorIndexOfSaleDate = CursorUtil.getColumnIndexOrThrow(_cursor, "sale_date");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final List<SalesTransaction> _result = new ArrayList<SalesTransaction>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SalesTransaction _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpColorDesign;
            _tmpColorDesign = _cursor.getString(_cursorIndexOfColorDesign);
            final int _tmpQuantity;
            _tmpQuantity = _cursor.getInt(_cursorIndexOfQuantity);
            final double _tmpPricePerUnit;
            _tmpPricePerUnit = _cursor.getDouble(_cursorIndexOfPricePerUnit);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            final String _tmpSaleDate;
            _tmpSaleDate = _cursor.getString(_cursorIndexOfSaleDate);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item = new SalesTransaction(_tmpId,_tmpProductName,_tmpColorDesign,_tmpQuantity,_tmpPricePerUnit,_tmpTotalAmount,_tmpSaleDate,_tmpTimestamp);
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
  public Flow<List<InventoryStock>> getAllStock() {
    final String _sql = "SELECT * FROM inventory_stock";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"inventory_stock"}, new Callable<List<InventoryStock>>() {
      @Override
      @NonNull
      public List<InventoryStock> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "product_name");
          final int _cursorIndexOfColorDesign = CursorUtil.getColumnIndexOrThrow(_cursor, "color_design");
          final int _cursorIndexOfCurrentStock = CursorUtil.getColumnIndexOrThrow(_cursor, "current_stock");
          final int _cursorIndexOfAlertThreshold = CursorUtil.getColumnIndexOrThrow(_cursor, "alert_threshold");
          final List<InventoryStock> _result = new ArrayList<InventoryStock>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final InventoryStock _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpColorDesign;
            _tmpColorDesign = _cursor.getString(_cursorIndexOfColorDesign);
            final int _tmpCurrentStock;
            _tmpCurrentStock = _cursor.getInt(_cursorIndexOfCurrentStock);
            final int _tmpAlertThreshold;
            _tmpAlertThreshold = _cursor.getInt(_cursorIndexOfAlertThreshold);
            _item = new InventoryStock(_tmpId,_tmpProductName,_tmpColorDesign,_tmpCurrentStock,_tmpAlertThreshold);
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
  public Object getStockByVariant(final String productName, final String colorDesign,
      final Continuation<? super InventoryStock> $completion) {
    final String _sql = "SELECT * FROM inventory_stock WHERE product_name = ? AND color_design = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, productName);
    _argIndex = 2;
    _statement.bindString(_argIndex, colorDesign);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<InventoryStock>() {
      @Override
      @Nullable
      public InventoryStock call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "product_name");
          final int _cursorIndexOfColorDesign = CursorUtil.getColumnIndexOrThrow(_cursor, "color_design");
          final int _cursorIndexOfCurrentStock = CursorUtil.getColumnIndexOrThrow(_cursor, "current_stock");
          final int _cursorIndexOfAlertThreshold = CursorUtil.getColumnIndexOrThrow(_cursor, "alert_threshold");
          final InventoryStock _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpColorDesign;
            _tmpColorDesign = _cursor.getString(_cursorIndexOfColorDesign);
            final int _tmpCurrentStock;
            _tmpCurrentStock = _cursor.getInt(_cursorIndexOfCurrentStock);
            final int _tmpAlertThreshold;
            _tmpAlertThreshold = _cursor.getInt(_cursorIndexOfAlertThreshold);
            _result = new InventoryStock(_tmpId,_tmpProductName,_tmpColorDesign,_tmpCurrentStock,_tmpAlertThreshold);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
