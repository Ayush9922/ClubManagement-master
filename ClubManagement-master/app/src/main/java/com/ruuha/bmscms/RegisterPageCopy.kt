package com.ruuha.bmscms

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.text.TextUtils
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import java.util.regex.Pattern

class RegisterPageCopy : AppCompatActivity() {

    private val helper = SQLiteDBHelper(this)
    private lateinit var register: Button
    private lateinit var uname: TextView
    private lateinit var bno: TextView
    private lateinit var em: TextView
    private lateinit var pass: TextView
    private lateinit var head: TextView
    private lateinit var heading: TextView
    private var un: String? = null
    private var b: String? = null
    private var ema: String? = null
    private var p: String? = null
    private lateinit var radioGroup: RadioGroup
    private var value: String? = null
    private lateinit var username: EditText
    private lateinit var email: EditText
    private lateinit var password: EditText
    private var rb: RadioButton? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.register_page)

        username = findViewById(R.id.et_u_name) as EditText
        email = findViewById(R.id.et_email) as EditText
        password = findViewById(R.id.et_password) as EditText

        uname = findViewById(R.id.linearLayout5) as TextView
        em = findViewById(R.id.constraintLayout3) as TextView
        pass = findViewById(R.id.password) as TextView
        bno = findViewById(R.id.linearLayout6) as TextView
        head = findViewById(R.id.textView13) as TextView
        register = findViewById(R.id.register_but) as Button

        heading = findViewById(R.id.textView13) as TextView
        val typeFace2 = Typeface.createFromAsset(assets, "fonts/Raleway-ExtraBold.ttf")
        heading.typeface = typeFace2

        radioGroup = findViewById(R.id.radio_Q1) as RadioGroup

        val i = radioGroup.checkedRadioButtonId
        if (i != -1) {
            rb = radioGroup.findViewById(i) as RadioButton
            value = rb?.text?.toString()
        }

        register.setOnClickListener {
            login()

            username.setText("")
            email.setText("")
            password.setText("")
            radioGroup.clearCheck()
        }
    }

    fun login() {
        if (TextUtils.isEmpty(username.text.toString().trim()) ||
            TextUtils.isEmpty(password.text.toString().trim()) ||
            TextUtils.isEmpty(email.text.toString().trim())
        ) {
            username.error = "Field Can't be Empty"
            email.error = "Field Can't be Empty"
            password.error = "Field Can't be Empty"
        }
        if (!usernameValidator(username.text.toString())) {
            username.error = "Must Contain a-z, 0-9, underscore, hyphen with Length at least 5 characters and maximum length of 15"
        }

        if (!emailValidator(email.text.toString())) {
            email.error = "Enter A valid Email address"
        } else {
            un = username.text.toString()
            b = value
            ema = email.text.toString()
            p = password.text.toString()

            val c = ContactRegister().apply {
                name = un
                branch = b
                this.email = ema
                pass = p
            }

            helper.insertContact(c)

            val i = Intent(this@RegisterPageCopy, OTPRegister::class.java)
            startActivity(i)
            finish()
        }
    }

    fun emailValidator(email: String): Boolean {
        val emailPattern = "^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$"
        val pattern = Pattern.compile(emailPattern)
        val matcher = pattern.matcher(email)
        return matcher.matches()
    }

    fun usernameValidator(username: String): Boolean {
        val unamePattern = "^[a-z0-9_-]{5,15}$"
        val pattern = Pattern.compile(unamePattern)
        val matcher = pattern.matcher(username)
        return matcher.matches()
    }
}
