package com.example.v

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "vins_world.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_ORDERS = "orders"

        private const val COLUMN_ID = "id"
        private const val COLUMN_ITEM_NAME = "item_name"
        private const val COLUMN_QUANTITY = "quantity"
        private const val COLUMN_TOTAL_PRICE = "total_price"
        private const val COLUMN_DELIVERY_TIME = "delivery_time"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = ("CREATE TABLE " + TABLE_ORDERS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_ITEM_NAME + " TEXT,"
                + COLUMN_QUANTITY + " INTEGER,"
                + COLUMN_TOTAL_PRICE + " INTEGER,"
                + COLUMN_DELIVERY_TIME + " TEXT" + ")")
        db?.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_ORDERS")
        onCreate(db)
    }

    fun addOrder(itemName: String, quantity: Int, totalPrice: Int, deliveryTime: String): Long {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put(COLUMN_ITEM_NAME, itemName)
        values.put(COLUMN_QUANTITY, quantity)
        values.put(COLUMN_TOTAL_PRICE, totalPrice)
        values.put(COLUMN_DELIVERY_TIME, deliveryTime)

        val id = db.insert(TABLE_ORDERS, null, values)
        db.close()
        return id
    }

    fun getAllOrders(): List<OrderRecord> {
        val orderList = mutableListOf<OrderRecord>()
        val db = this.readableDatabase
        val selectQuery = "SELECT * FROM $TABLE_ORDERS ORDER BY $COLUMN_ID DESC"
        val cursor = db.rawQuery(selectQuery, null)

        if (cursor.moveToFirst()) {
            do {
                val order = OrderRecord(
                    cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ITEM_NAME)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTITY)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_TOTAL_PRICE)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DELIVERY_TIME))
                )
                orderList.add(order)
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return orderList
    }
}

data class OrderRecord(
    val id: Int,
    val itemName: String,
    val quantity: Int,
    val totalPrice: Int,
    val deliveryTime: String
)
