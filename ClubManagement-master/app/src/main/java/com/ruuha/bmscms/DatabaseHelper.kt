package com.ruuha.bmscms

import android.content.ContentValues
import android.content.Context
import android.database.SQLException
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import java.util.ArrayList

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    private var dbHelper: DatabaseHelper? = null
    private var db: SQLiteDatabase? = null

    private val dropBeneficiaryTable = "DROP TABLE IF EXISTS $TABLE_NAME"

    companion object {
        private const val DATABASE_VERSION = 3
        private const val DATABASE_NAME = "StudentManager.db"

        const val TABLE_NAME = "student"
        const val _USN = "_id"
        const val COLUMN_NAME = "student_name"
        const val COLUMN_EMAIL = "student_email"
        const val COLUMN_BRANCH = "student_branch"
        const val COLUMN_CLUB = "student_club"
        const val COLUMN_CONTACT = "student_contact"
    }

    override fun onCreate(sqLiteDatabase: SQLiteDatabase) {
        val sqlCreateFavoriteTable = ("CREATE TABLE " + TABLE_NAME + " (" +
                _USN + " TEXT NOT NULL," +
                COLUMN_NAME + " TEXT NOT NULL, " +
                COLUMN_EMAIL + " TEXT NOT NULL, " +
                COLUMN_BRANCH + " TEXT NOT NULL, " +
                COLUMN_CLUB + " TEXT NOT NULL, " +
                COLUMN_CONTACT + " TEXT NOT NULL " +
                "); ")
        sqLiteDatabase.execSQL(sqlCreateFavoriteTable)
    }

    @Throws(SQLException::class)
    fun open(): DatabaseHelper {
        db = dbHelper?.writableDatabase
        return this
    }

    override fun close() {
        dbHelper?.close()
    }

    override fun onUpgrade(db1: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db1.execSQL(dropBeneficiaryTable)
        onCreate(db1)
    }

    fun addBeneficiary(studentGetterSetter: StudentGetterSetter) {
        val database = this.writableDatabase
        val values = ContentValues()
        values.put(_USN, studentGetterSetter.usn)
        values.put(COLUMN_NAME, studentGetterSetter.name)
        values.put(COLUMN_EMAIL, studentGetterSetter.email)
        values.put(COLUMN_BRANCH, studentGetterSetter.branch)
        values.put(COLUMN_CLUB, studentGetterSetter.club)
        values.put(COLUMN_CONTACT, studentGetterSetter.contact)

        database.insert(TABLE_NAME, null, values)
        database.close()
    }

    fun checkUser(email: String): Boolean {
        val columns = arrayOf(_USN)
        val database = this.readableDatabase
        val selection = "$COLUMN_EMAIL = ?"
        val selectionArgs = arrayOf(email)

        val cursor = database.query(
            TABLE_NAME,
            columns,
            selection,
            selectionArgs,
            null,
            null,
            null
        )
        val cursorCount = cursor.count
        cursor.close()
        database.close()

        return cursorCount > 0
    }

    val allBeneficiary: List<StudentGetterSetter>
        get() {
            val columns = arrayOf(
                _USN,
                COLUMN_NAME,
                COLUMN_EMAIL,
                COLUMN_BRANCH,
                COLUMN_CLUB,
                COLUMN_CONTACT
            )
            val sortOrder = "$COLUMN_NAME ASC"
            val studentGetterSetterList = ArrayList<StudentGetterSetter>()
            val database = this.readableDatabase

            val cursor = database.query(
                TABLE_NAME,
                columns,
                null,
                null,
                null,
                null,
                sortOrder
            )

            if (cursor.moveToFirst()) {
                do {
                    val studentGetterSetter = StudentGetterSetter()
                    studentGetterSetter.usn = cursor.getString(cursor.getColumnIndex(_USN))
                    studentGetterSetter.name = cursor.getString(cursor.getColumnIndex(COLUMN_NAME))
                    studentGetterSetter.email = cursor.getString(cursor.getColumnIndex(COLUMN_EMAIL))
                    studentGetterSetter.branch = cursor.getString(cursor.getColumnIndex(COLUMN_BRANCH))
                    studentGetterSetter.club = cursor.getString(cursor.getColumnIndex(COLUMN_CLUB))
                    studentGetterSetter.contact = cursor.getString(cursor.getColumnIndex(COLUMN_CONTACT))
                    studentGetterSetterList.add(studentGetterSetter)
                } while (cursor.moveToNext())
            }
            cursor.close()
            database.close()

            return studentGetterSetterList
        }
}
