package com.ruuha.bmscms

import android.provider.BaseColumns

object StudentContract {
    object StudentEntry : BaseColumns {
        const val TABLE_NAME = "student"
        const val COLUMN_NAME = "student_name"
        const val COLUMN_EMAIL = "student_email"
        const val COLUMN_BRANCH = "student_branch"
        const val COLUMN_CLUB = "student_club"
        const val COLUMN_CONTACT = "student_contact"
    }
}
