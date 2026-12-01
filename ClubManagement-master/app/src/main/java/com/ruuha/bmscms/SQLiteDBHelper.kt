package com.ruuha.bmscms

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class SQLiteDBHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    private var db: SQLiteDatabase? = null

    companion object {
        const val DATABASE_NAME = "Main.db"
        const val DATABASE_VERSION = 1
        const val TABLE_NAME = "users"
        const val COLUMN_ID = "userid"
        const val COLUMN_USERNAME = "username"
        const val COLUMN_BRANCH = "branch"
        const val COLUMN_EMAIL = "email"
        const val COLUMN_PASSWORD = "password"
        const val COLUMN_MOBILE = "mobile"

        private const val CREATE_TABLE_QUERY =
            ("CREATE TABLE " + TABLE_NAME + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_USERNAME + " TEXT NOT NULL, " +
                    COLUMN_BRANCH + " TEXT , " +
                    COLUMN_EMAIL + " TEXT NOT NULL, " +
                    COLUMN_PASSWORD + " TEXT NOT NULL, " +
                    COLUMN_MOBILE + " TEXT  " + ")")
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(CREATE_TABLE_QUERY)
        this.db = db
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        this.onCreate(db)
    }

    fun insertContact(c: ContactRegister) {
        val database = this.writableDatabase
        val cv = ContentValues()
        cv.put(COLUMN_USERNAME, c.name)
        cv.put(COLUMN_BRANCH, c.branch)
        cv.put(COLUMN_EMAIL, c.email)
        cv.put(COLUMN_PASSWORD, c.pass)
        cv.put(COLUMN_MOBILE, c.mobile)

        database.insert(TABLE_NAME, null, cv)
        database.close()
    }

    fun searchPass(username: String): String {
        val database = this.readableDatabase
        val query = "SELECT username ,password FROM $TABLE_NAME"
        val cursor = database.rawQuery(query, null)
        var a: String
        var b = "NOT FOUND IN DIRECTORY"
        if (cursor.moveToFirst()) {
            do {
                a = cursor.getString(0)
                if (a == username) {
                    b = cursor.getString(1)
                    break
                }
            } while (cursor.moveToNext())
        }
        cursor.close()
        database.close()
        return b
    }
}
