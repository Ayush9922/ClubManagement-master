package com.ruuha.bmscms

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.support.design.widget.FloatingActionButton
import android.support.v4.app.ActivityCompat
import android.support.v4.content.ContextCompat
import android.support.v7.app.AlertDialog
import android.support.v7.app.AppCompatActivity
import android.telephony.SmsManager
import android.text.TextUtils
import android.util.Log
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.dexafree.materialList.card.Card
import com.dexafree.materialList.card.CardProvider
import com.dexafree.materialList.card.OnActionClickListener
import com.dexafree.materialList.card.action.TextViewAction
import com.dexafree.materialList.view.MaterialListView
import com.squareup.picasso.RequestCreator
import java.util.Random

class EventHandler : AppCompatActivity() {

    private lateinit var materialListView: MaterialListView

    companion object {
        private const val MY_PERMISSION_REQUEST_SEND_SMS = 0
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.event_handler)
        initializeViews()

        val fab = findViewById(R.id.fab) as FloatingActionButton
        fab.setOnClickListener {
            val i = Intent(this@EventHandler, EventCrud::class.java)
            startActivity(i)
        }
    }

    private fun initializeViews() {
        materialListView = findViewById(R.id.material_listview) as MaterialListView
    }

    private fun bindData() {
        materialListView.adapter.clearAll()
        if (MyDataManager.getEvents().size > 0) {
            for (eh in MyDataManager.getEvents()) {
                createCard(eh)
            }
        }
    }

    private fun getRandomImage(): Int {
        val images = intArrayOf(R.drawable.img1, R.drawable.img4, R.drawable.img3, R.drawable.img4)
        val image = Random().nextInt(images.size)
        return images[image]
    }

    private fun createCard(eh: EventHelper) {
        val name = eh.name ?: ""
        val date = eh.date ?: ""
        val card = Card.Builder(this)
            .withProvider(CardProvider())
            .setLayout(R.layout.material_basic_image_buttons_card_layout)
            .setTitle(name)
            .setTitleGravity(Gravity.CENTER_HORIZONTAL)
            .setSubtitle(date)
            .setSubtitleGravity(Gravity.CENTER_HORIZONTAL)
            .setDescription(eh.description ?: "")
            .setDescriptionGravity(Gravity.CENTER_HORIZONTAL)
            .setDrawable(getRandomImage())
            .setDrawableConfiguration(object : CardProvider.OnImageConfigListener {
                override fun onImageConfigure(requestCreator: RequestCreator) {
                    requestCreator.resize(121, 121)
                }
            })
            .addAction(
                R.id.right_text_button, TextViewAction(this)
                    .setText("REGISTER")
                    .setTextResourceColor(R.color.textColorInTextView)
                    .setListener(object : OnActionClickListener {
                        override fun onActionClicked(view: View, card: Card) {
                            val mbuilder = AlertDialog.Builder(this@EventHandler)
                            val mView = layoutInflater.inflate(R.layout.event_registerinflate, null)
                            val mContact = mView.findViewById(R.id.editContact) as EditText
                            val btnEvent = mView.findViewById(R.id.btnregisterEvent) as Button

                            val permissionRequestCode = 1

                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                                if (checkSelfPermission(Manifest.permission.SEND_SMS) == PackageManager.PERMISSION_DENIED) {
                                    Log.d("permission", "permission denied to SEND_SMS - requesting it")
                                    val permissions = arrayOf(Manifest.permission.SEND_SMS)
                                    requestPermissions(permissions, permissionRequestCode)
                                }
                            }

                            btnEvent.setOnClickListener {
                                val myNum = mContact.text.toString().trim()
                                val myMsg = "You successfully registered to " + name + " which is to be conducted on " + date
                                if (myNum.isEmpty()) {
                                    Toast.makeText(this@EventHandler, "Field cant be Empty", Toast.LENGTH_SHORT).show()
                                } else if (TextUtils.isDigitsOnly(myNum)) {
                                    val smsManager = SmsManager.getDefault()
                                    smsManager.sendTextMessage(myNum, null, myMsg, null, null)
                                    Toast.makeText(this@EventHandler, "Registration message Sent", Toast.LENGTH_SHORT).show()
                                } else {
                                    Toast.makeText(this@EventHandler, "Please Enter Integer only", Toast.LENGTH_SHORT).show()
                                }
                            }
                            mbuilder.setView(mView)
                            val dialog = mbuilder.create()
                            dialog.show()
                        }
                    })
            )
            .addAction(
                R.id.left_text_button, TextViewAction(this)
                    .setText("EDIT")
                    .setTextResourceColor(R.color.textColorInTextView)
                    .setListener(object : OnActionClickListener {
                        override fun onActionClicked(view: View, card: Card) {
                            val i = Intent(this@EventHandler, EventCrud::class.java)
                            i.putExtra("KEY_EVENT", eh.id)
                            startActivity(i)
                        }
                    })
            )
            .endConfig()
            .build()

        materialListView.adapter.add(card)
    }

    fun myMessage() {}

    fun sendSms(v: View) {
        val permissionCheck = ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS)
        if (permissionCheck == PackageManager.PERMISSION_GRANTED) {
            myMessage()
        } else {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.SEND_SMS), MY_PERMISSION_REQUEST_SEND_SMS)
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        when (requestCode) {
            MY_PERMISSION_REQUEST_SEND_SMS -> {
                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    myMessage()
                } else {
                    Toast.makeText(this, "You don't have Required Permission", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        bindData()
    }
}
