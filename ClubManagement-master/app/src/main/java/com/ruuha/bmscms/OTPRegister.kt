package com.ruuha.bmscms

import android.content.Intent
import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.google.firebase.FirebaseException
import com.google.firebase.FirebaseTooManyRequestsException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthProvider
import java.util.concurrent.TimeUnit
import java.util.regex.Pattern

class OTPRegister : AppCompatActivity() {

    private lateinit var mobileNumber: EditText
    private lateinit var otpEditview: EditText
    private lateinit var submit: Button
    private lateinit var otpButton: Button
    private lateinit var textview: TextView
    private lateinit var otp: TextView

    private lateinit var mAuth: FirebaseAuth

    var mVerificationInProgress = false
    var mVerificationId: String? = null
    var mResendToken: PhoneAuthProvider.ForceResendingToken? = null
    private lateinit var mCallbacks: PhoneAuthProvider.OnVerificationStateChangedCallbacks

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.otp_register)

        mobileNumber = findViewById(R.id.mobileNumber) as EditText
        submit = findViewById(R.id.submit) as Button
        otpEditview = findViewById(R.id.otp_editText) as EditText
        otpButton = findViewById(R.id.otp_button) as Button
        textview = findViewById(R.id.textView) as TextView
        otp = findViewById(R.id.otp) as TextView

        mAuth = FirebaseAuth.getInstance()

        mCallbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
            override fun onVerificationCompleted(phoneAuthCredential: PhoneAuthCredential) {
                Toast.makeText(this@OTPRegister, "Insert received OTP", Toast.LENGTH_LONG).show()
            }

            override fun onVerificationFailed(e: FirebaseException) {
                Toast.makeText(this@OTPRegister, "Verification fail", Toast.LENGTH_LONG).show()
                if (e is FirebaseAuthInvalidCredentialsException) {
                    Toast.makeText(this@OTPRegister, "Invalid mob no", Toast.LENGTH_LONG).show()
                } else if (e is FirebaseTooManyRequestsException) {
                    Toast.makeText(this@OTPRegister, "Quota over", Toast.LENGTH_LONG).show()
                }
            }

            override fun onCodeSent(verificationId: String, token: PhoneAuthProvider.ForceResendingToken) {
                Toast.makeText(this@OTPRegister, "Verification code sent to mobile", Toast.LENGTH_LONG).show()
                mVerificationId = verificationId
                mResendToken = token
                mobileNumber.visibility = View.GONE
                submit.visibility = View.GONE
                textview.visibility = View.GONE
                otpButton.visibility = View.VISIBLE
                otpEditview.visibility = View.VISIBLE
                otp.visibility = View.VISIBLE
            }
        }

        submit.setOnClickListener {
            if (!mobileValidator(mobileNumber.text.toString())) {
                mobileNumber.error = "Enter a valid Mobile Number"
            } else {
                PhoneAuthProvider.getInstance().verifyPhoneNumber(
                    "+91" + mobileNumber.text.toString(),
                    60,
                    TimeUnit.SECONDS,
                    this@OTPRegister,
                    mCallbacks
                )
            }
        }

        otpButton.setOnClickListener {
            val verificationId = mVerificationId
            if (verificationId != null) {
                val credential = PhoneAuthProvider.getCredential(verificationId, otpEditview.text.toString())
                signInWithPhoneAuthCredential(credential)
            }
        }
    }

    fun mobileValidator(mobile: String): Boolean {
        val mobilePattern = "^[7-9][0-9]{9}$"
        val pattern = Pattern.compile(mobilePattern)
        val matcher = pattern.matcher(mobile)
        return matcher.matches()
    }

    private fun signInWithPhoneAuthCredential(credential: PhoneAuthCredential) {
        mAuth.signInWithCredential(credential)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Toast.makeText(this@OTPRegister, "Verification done", Toast.LENGTH_LONG).show()
                    val go = Intent(this@OTPRegister, LoginPage::class.java)
                    startActivity(go)
                } else {
                    if (task.exception is FirebaseAuthInvalidCredentialsException) {
                        Toast.makeText(this@OTPRegister, "Verification failed code invalid", Toast.LENGTH_LONG).show()
                    }
                }
            }
    }
}
