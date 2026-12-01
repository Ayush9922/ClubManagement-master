package com.ruuha.bmscms

import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.support.design.widget.Snackbar
import android.support.design.widget.TextInputEditText
import android.support.design.widget.TextInputLayout
import android.support.v4.app.NotificationCompat
import android.support.v4.widget.NestedScrollView
import android.support.v7.app.AppCompatActivity
import android.support.v7.widget.AppCompatButton
import android.support.v7.widget.AppCompatTextView
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast

class StudentDetailsInput : AppCompatActivity(), View.OnClickListener, AdapterView.OnItemSelectedListener {

    private val activity: AppCompatActivity = this

    private lateinit var spinner: Spinner
    private var dbHelperClub: DBHelperClub? = null

    private lateinit var nestedScrollView: NestedScrollView

    private lateinit var textInputLayoutName: TextInputLayout
    private lateinit var textInputLayoutUsn: TextInputLayout
    private lateinit var textInputLayoutBranch: TextInputLayout
    private lateinit var textInputLayoutEmail: TextInputLayout
    private lateinit var textInputLayoutContact: TextInputLayout

    private lateinit var textInputEditTextName: TextInputEditText
    private lateinit var textInputEditTextUsn: TextInputEditText
    private lateinit var textInputEditTextBranch: TextInputEditText
    private lateinit var textInputEditTextEmail: TextInputEditText
    private lateinit var textInputEditTextContact: TextInputEditText

    private lateinit var appCompatButtonRegister: AppCompatButton
    private lateinit var appCompatTextViewStudList: AppCompatTextView
    private lateinit var ap1: AppCompatTextView

    private lateinit var inputValidation: InputValidation
    private lateinit var databaseHelper: DatabaseHelper
    private lateinit var studentGetterSetter: StudentGetterSetter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.studentdetail_new)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        initViews()
        initObjects()
        initListeners()
    }

    private fun initViews() {
        nestedScrollView = findViewById(R.id.nestedScrollView) as NestedScrollView

        textInputLayoutName = findViewById(R.id.textInputLayoutName) as TextInputLayout
        textInputLayoutUsn = findViewById(R.id.textInputLayoutUsn) as TextInputLayout
        textInputLayoutBranch = findViewById(R.id.textInputLayoutBranch) as TextInputLayout
        textInputLayoutEmail = findViewById(R.id.textInputLayoutEmail) as TextInputLayout
        textInputLayoutContact = findViewById(R.id.textInputLayoutContact) as TextInputLayout

        textInputEditTextName = findViewById(R.id.textInputEditTextName) as TextInputEditText
        textInputEditTextUsn = findViewById(R.id.textInputEditTextUsn) as TextInputEditText
        textInputEditTextBranch = findViewById(R.id.textInputEditTextBranch) as TextInputEditText
        textInputEditTextEmail = findViewById(R.id.textInputEditTextEmail) as TextInputEditText
        textInputEditTextContact = findViewById(R.id.textInputEditTextContact) as TextInputEditText

        spinner = findViewById(R.id.spinner) as Spinner
        spinner.onItemSelectedListener = this
        loadSpinnerData()

        appCompatButtonRegister = findViewById(R.id.appCompatButtonRegister) as AppCompatButton
        appCompatTextViewStudList = findViewById(R.id.appCompatTextViewStudList) as AppCompatTextView

        ap1 = findViewById(R.id.heading) as AppCompatTextView
        val typeFace1 = Typeface.createFromAsset(assets, "fonts/Raleway-ExtraBold.ttf")
        ap1.typeface = typeFace1
    }

    private fun initListeners() {
        appCompatButtonRegister.setOnClickListener(this)
        appCompatTextViewStudList.setOnClickListener(this)
    }

    private fun initObjects() {
        inputValidation = InputValidation(activity)
        databaseHelper = DatabaseHelper(activity)
        studentGetterSetter = StudentGetterSetter()
    }

    override fun onClick(v: View) {
        when (v.id) {
            R.id.appCompatButtonRegister -> postDataToSQLite()
            R.id.appCompatTextViewStudList -> {
                val accountsIntent = Intent(activity, StudentList::class.java).apply {
                    putExtra("USN", textInputEditTextUsn.text.toString().trim())
                    putExtra("NAME", textInputEditTextName.text.toString().trim())
                    putExtra("EMAIL", textInputEditTextEmail.text.toString().trim())
                    putExtra("BRANCH", textInputEditTextBranch.text.toString().trim())
                    putExtra("CONTACT", textInputEditTextContact.text.toString().trim())
                    putExtra("CLUB", spinner.selectedItem?.toString() ?: "")
                }
                emptyInputEditText()
                startActivity(accountsIntent)
            }
        }
    }

    private fun postDataToSQLite() {
        if (!inputValidation.isInputEditTextFilled(textInputEditTextName, textInputLayoutName, getString(R.string.error_message_name))) {
            return
        }
        if (!inputValidation.isInputEditTextFilled(textInputEditTextEmail, textInputLayoutEmail, getString(R.string.error_message_email))) {
            return
        }
        if (!inputValidation.isInputEditTextEmail(textInputEditTextEmail, textInputLayoutEmail, getString(R.string.error_message_email))) {
            return
        }

        if (!databaseHelper.checkUser(textInputEditTextEmail.text.toString().trim())) {
            studentGetterSetter.usn = textInputEditTextUsn.text.toString().trim()
            studentGetterSetter.name = textInputEditTextName.text.toString().trim()
            studentGetterSetter.email = textInputEditTextEmail.text.toString().trim()
            studentGetterSetter.branch = textInputEditTextBranch.text.toString().trim()
            studentGetterSetter.club = spinner.selectedItem?.toString() ?: ""
            studentGetterSetter.contact = textInputEditTextContact.text.toString().trim()

            databaseHelper.addBeneficiary(studentGetterSetter)

            val accountsIntent = Intent(activity, StudentList::class.java)
            sendNotification()
            Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show()

            accountsIntent.putExtra("USN", textInputEditTextUsn.text.toString().trim())
            accountsIntent.putExtra("NAME", textInputEditTextName.text.toString().trim())
            accountsIntent.putExtra("EMAIL", textInputEditTextEmail.text.toString().trim())
            accountsIntent.putExtra("BRANCH", textInputEditTextBranch.text.toString().trim())
            accountsIntent.putExtra("CONTACT", textInputEditTextContact.text.toString().trim())
            accountsIntent.putExtra("CLUB", spinner.selectedItem?.toString() ?: "")
            emptyInputEditText()
            startActivity(accountsIntent)
        } else {
            Snackbar.make(nestedScrollView, getString(R.string.error_email_exists), Snackbar.LENGTH_LONG).show()
        }
    }

    private fun sendNotification() {
        val mBuilder = NotificationCompat.Builder(this)
            .setSmallIcon(R.drawable.acc)
            .setContentTitle(" Registration Succesfull")
            .setContentText("You Succesfully made a  Registration to LPU ClubSystem")

        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(0, mBuilder.build())
    }

    private fun emptyInputEditText() {
        textInputEditTextName.setText(null)
        textInputEditTextUsn.setText(null)
        textInputEditTextBranch.setText(null)
        textInputEditTextEmail.setText(null)
        textInputEditTextContact.setText(null)
        spinner.setSelection(0)
    }

    private fun loadSpinnerData() {
        dbHelperClub = DBHelperClub(this, "ClubDB.sqlite", null, 2)
        val lables = dbHelperClub?.allLabels ?: emptyList()
        val dataAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, lables)
        dataAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = dataAdapter
    }

    override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {}

    override fun onNothingSelected(parent: AdapterView<*>?) {}
}
