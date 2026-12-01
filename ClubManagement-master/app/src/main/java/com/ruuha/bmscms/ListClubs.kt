package com.ruuha.bmscms

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Typeface
import android.graphics.drawable.BitmapDrawable
import android.net.Uri
import android.os.Bundle
import android.support.v4.app.ActivityCompat
import android.support.v7.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import java.io.ByteArrayOutputStream
import java.io.FileNotFoundException

class ListClubs : AppCompatActivity() {

    private lateinit var editname: EditText
    private lateinit var editcm: EditText
    private lateinit var editContact: EditText
    private lateinit var btnchoose: Button
    private lateinit var btnadd: Button
    private lateinit var btnlist: Button
    private lateinit var heading: TextView
    private lateinit var imageView: ImageView

    companion object {
        var dbHelperClub: DBHelperClub? = null
        const val REQUEST_CODE_GALLERY = 999

        @JvmStatic
        fun imageViewToByte(image: ImageView): ByteArray {
            val bitmap = (image.drawable as BitmapDrawable).bitmap
            val stream = ByteArrayOutputStream()
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
            return stream.toByteArray()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.add_club_details)
        init()
        dbHelperClub = DBHelperClub(this, "ClubDB.sqlite", null, 2)
        dbHelperClub?.queryData("CREATE TABLE IF NOT EXISTS CLUB_TABLE (Id INTEGER PRIMARY KEY AUTOINCREMENT, name VARCHAR,C_manager VARCHAR,contact VARCHAR,image BLOG)")

        btnchoose.setOnClickListener {
            ActivityCompat.requestPermissions(
                this@ListClubs,
                arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE),
                REQUEST_CODE_GALLERY
            )
        }

        btnadd.setOnClickListener {
            try {
                dbHelperClub?.insertData(
                    editname.text.toString().trim(),
                    editcm.text.toString().trim(),
                    editContact.text.toString().trim(),
                    imageViewToByte(imageView)
                )
                Toast.makeText(applicationContext, "Added Successfully", Toast.LENGTH_SHORT).show()
                editname.setText("")
                editcm.setText("")
                editContact.setText("")
                imageView.setImageResource(R.drawable.acc)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        btnlist.setOnClickListener {
            val intent = Intent(this@ListClubs, ClubList::class.java)
            startActivity(intent)
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        if (requestCode == REQUEST_CODE_GALLERY) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                val intent = Intent(Intent.ACTION_PICK)
                intent.type = "image/*"
                startActivityForResult(intent, REQUEST_CODE_GALLERY)
            } else {
                Toast.makeText(applicationContext, "You don't have permission to access File location", Toast.LENGTH_SHORT).show()
            }
            return
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        if (requestCode == REQUEST_CODE_GALLERY && resultCode == RESULT_OK && data != null) {
            val uri: Uri? = data.data
            if (uri != null) {
                try {
                    val inputstream = contentResolver.openInputStream(uri)
                    val bitmap = BitmapFactory.decodeStream(inputstream)
                    imageView.setImageBitmap(bitmap)
                } catch (e: FileNotFoundException) {
                    e.printStackTrace()
                }
            }
        }
        super.onActivityResult(requestCode, resultCode, data)
    }

    fun init() {
        editname = findViewById(R.id.etname) as EditText
        editcm = findViewById(R.id.etcm) as EditText
        editContact = findViewById(R.id.etcmContact) as EditText
        btnchoose = findViewById(R.id.btnchoose) as Button
        btnadd = findViewById(R.id.btnUpdate) as Button
        btnlist = findViewById(R.id.btnlist) as Button
        imageView = findViewById(R.id.imageView) as ImageView

        heading = findViewById(R.id.Tv_gen_bill) as TextView
        val typeFace2 = Typeface.createFromAsset(assets, "fonts/Raleway-ExtraBold.ttf")
        heading.typeface = typeFace2
    }
}
