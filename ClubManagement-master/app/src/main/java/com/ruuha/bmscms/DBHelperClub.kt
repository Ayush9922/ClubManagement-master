package com.ruuha.bmscms

import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import java.util.ArrayList

class DBHelperClub @JvmOverloads constructor(
    context: Context?,
    name: String? = DATABASE_NAME,
    factory: SQLiteDatabase.CursorFactory? = null,
    version: Int = DATABASE_VERSION
) : SQLiteOpenHelper(context, DATABASE_NAME, factory, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME = "Club.db"
        const val DATABASE_VERSION = 2
        const val TABLE_NAME = "CLUB_TABLE"
    }

    fun queryData(sql: String) {
        val database = writableDatabase
        database.execSQL(sql)
    }

    fun insertData(name: String, cManager: String, contact: String, image: ByteArray) {
        val database = writableDatabase
        val sql = "INSERT INTO $TABLE_NAME VALUES (NULL,?, ? , ?, ?)"
        val statement = database.compileStatement(sql)
        statement.clearBindings()

        statement.bindString(1, name)
        statement.bindString(2, cManager)
        statement.bindString(3, contact)
        statement.bindBlob(4, image)

        statement.executeInsert()
    }

    fun updateData(id: Int, name: String, cManager: String, contact: String, image: ByteArray) {
        val database = writableDatabase
        val sql = "UPDATE CLUB_TABLE SET name = ? , C_manager = ? , contact  = ?,image =? WHERE Id = ?"
        val statement = database.compileStatement(sql)

        statement.bindString(1, name)
        statement.bindString(2, cManager)
        statement.bindString(3, contact)
        statement.bindBlob(4, image)
        statement.bindDouble(5, id.toDouble())

        statement.execute()
        database.close()
    }

    fun deleteData(id: Int) {
        val database = writableDatabase
        val sql = "DELETE FROM CLUB_TABLE WHERE Id = ?"
        val statement = database.compileStatement(sql)

        statement.clearBindings()
        statement.bindDouble(1, id.toDouble())

        statement.execute()
        database.close()
    }

    fun getData(sql: String): Cursor {
        val database = readableDatabase
        return database.rawQuery(sql, null)
    }

    val allLabels: List<String>
        get() {
            val labels = ArrayList<String>()
            val selectQuery = "SELECT * FROM CLUB_TABLE"
            val db = this.readableDatabase
            val cursor = db.rawQuery(selectQuery, null)

            if (cursor.moveToFirst()) {
                do {
                    labels.add(cursor.getString(1))
                } while (cursor.moveToNext())
            }

            cursor.close()
            db.close()
            return labels
        }

    override fun onCreate(db: SQLiteDatabase) {}

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {}
}
