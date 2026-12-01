package com.ruuha.bmscms

import android.content.Intent
import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.firebase.ui.auth.AuthUI
import com.google.android.gms.common.ConnectionResult
import com.google.android.gms.common.api.GoogleApiClient
import com.google.firebase.auth.FirebaseAuth

class LoginPage : AppCompatActivity(), GoogleApiClient.OnConnectionFailedListener {

    private lateinit var login: Button
    private lateinit var pwd: EditText
    private lateinit var un: EditText
    private var mAuth: FirebaseAuth? = null
    private val helper = SQLiteDBHelper(this)

    companion object {
        private const val RC_SIGN_IN = 0
        private const val TAG = "LOGIN_PAGE"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login_page)

        login = findViewById(R.id.login1) as Button
        un = findViewById(R.id.un) as EditText
        pwd = findViewById(R.id.pwd) as EditText

        login.setOnClickListener {
            val username = un.text.toString()
            val password = pwd.text.toString()

            val passw = helper.searchPass(username)
            if (passw == password) {
                mAuth = FirebaseAuth.getInstance()
                if (mAuth?.currentUser != null) {
                    val go = Intent(this@LoginPage, HomePage::class.java)
                    startActivity(go)
                } else {
                    startActivityForResult(
                        AuthUI.getInstance()
                            .createSignInIntentBuilder()
                            .setProviders(
                                AuthUI.FACEBOOK_PROVIDER,
                                AuthUI.EMAIL_PROVIDER,
                                AuthUI.GOOGLE_PROVIDER
                            )
                            .build(),
                        RC_SIGN_IN
                    )
                }
            } else {
                un.error = "No such Username"
                pwd.error = "No such Password"
                Toast.makeText(this@LoginPage, "Invalid Credentials", Toast.LENGTH_SHORT).show()
            }
            un.setText("")
            pwd.setText("")
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == RC_SIGN_IN) {
            if (resultCode == RESULT_OK) {
                val go = Intent(this@LoginPage, HomePage::class.java)
                startActivity(go)
            } else {
                Toast.makeText(this, "Not authenticated", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onConnectionFailed(connectionResult: ConnectionResult) {
        Toast.makeText(this, "Connection Failed!!", Toast.LENGTH_SHORT).show()
    }
}
