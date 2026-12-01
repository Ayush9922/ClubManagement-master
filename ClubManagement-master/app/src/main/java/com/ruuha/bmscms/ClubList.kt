package com.ruuha.bmscms

import android.Manifest
import android.app.Activity
import android.app.Dialog
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.support.v4.app.ActivityCompat
import android.support.v7.app.AlertDialog
import android.support.v7.app.AppCompatActivity
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.Button
import android.widget.EditText
import android.widget.GridView
import android.widget.ImageView
import android.widget.Toast
import java.io.FileNotFoundException
import java.util.ArrayList

class ClubList : AppCompatActivity() {

    private lateinit var gridView: GridView
    private lateinit var list: ArrayList<CustomClubInflate>
    private var adapter: ClubListAdapter? = null
    private var dbHelperClub: DBHelperClub? = null
    private var imageViewClub: ImageView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.list_club)
        dbHelperClub = DBHelperClub(this, "ClubDB.sqlite", null, 2)
        gridView = findViewById(R.id.gridview) as GridView
        list = ArrayList()
        adapter = ClubListAdapter(this, R.layout.custom_clubgridview, list)
        gridView.adapter = adapter

        try {
            val cursor = dbHelperClub?.getData("SELECT * FROM CLUB_TABLE")
            list.clear()
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    val id = cursor.getInt(0)
                    val name = cursor.getString(1)
                    val cm = cursor.getString(2)
                    val ct = cursor.getString(3)
                    val image = cursor.getBlob(4)

                    list.add(CustomClubInflate(id, name, cm, ct, image))
                }
                cursor.close()
            }
            adapter?.notifyDataSetChanged()
        } catch (error: Exception) {
            Log.e("Error In Program :", error.message ?: "")
        }

        gridView.onItemLongClickListener = AdapterView.OnItemLongClickListener { _, _, position, _ ->
            val items = arrayOf<CharSequence>("Update", "Delete")
            val dialog = AlertDialog.Builder(this@ClubList)

            dialog.setTitle("choose an Action")
            dialog.setItems(items) { _, item ->
                if (item == 0) {
                    val c = dbHelperClub?.getData("SELECT Id FROM CLUB_TABLE")
                    val arrID = ArrayList<Int>()
                    if (c != null) {
                        while (c.moveToNext()) {
                            arrID.add(c.getInt(0))
                        }
                        c.close()
                    }
                    if (position < arrID.size) {
                        showDialogUpdate(this@ClubList, arrID[position])
                    }
                } else {
                    val c = dbHelperClub?.getData("SELECT Id FROM CLUB_TABLE")
                    val arrID = ArrayList<Int>()
                    if (c != null) {
                        while (c.moveToNext()) {
                            arrID.add(c.getInt(0))
                        }
                        c.close()
                    }
                    if (position < arrID.size) {
                        showDialogDelete(arrID[position])
                    }
                }
            }
            dialog.show()
            true
        }
    }

    private fun showDialogDelete(idclub: Int) {
        val dialogDelete = AlertDialog.Builder(this@ClubList)

        dialogDelete.setTitle("WARNING!!")
        dialogDelete.setMessage("Are You Sure you Want to delete ?")

        dialogDelete.setPositiveButton("OKAY") { _, _ ->
            try {
                dbHelperClub?.deleteData(idclub)
                Toast.makeText(applicationContext, "Delete Successful!!", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Log.e("Error messgae :", e.message ?: "")
            }
            updateClubList()
        }

        dialogDelete.setNegativeButton("CANCEL") { dialog, _ ->
            dialog.dismiss()
        }
        dialogDelete.show()
    }

    private fun updateClubList() {
        try {
            val cursor = dbHelperClub?.getData("SELECT * FROM CLUB_TABLE")
            list.clear()
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    val id = cursor.getInt(0)
                    val name = cursor.getString(1)
                    val cm = cursor.getString(2)
                    val ct = cursor.getString(3)
                    val image = cursor.getBlob(4)

                    list.add(CustomClubInflate(id, name, cm, ct, image))
                }
                cursor.close()
            }
            adapter?.notifyDataSetChanged()
        } catch (e: Exception) {
            Log.e("Error Caught :", e.message ?: "")
        }
    }

    private fun showDialogUpdate(activity: Activity, position: Int) {
        val dialog = Dialog(activity)
        dialog.setContentView(R.layout.update_club_activitycopy)
        dialog.setTitle("Update")

        imageViewClub = dialog.findViewById(R.id.imageView3) as ImageView
        val editName = dialog.findViewById(R.id.editText) as EditText
        val editManager = dialog.findViewById(R.id.editText2) as EditText
        val editContact = dialog.findViewById(R.id.editText3) as EditText
        val btnUpdate = dialog.findViewById(R.id.btnUpdate) as Button

        val width = (activity.resources.displayMetrics.widthPixels * 0.95).toInt()
        val height = (activity.resources.displayMetrics.heightPixels * 0.70).toInt()

        dialog.window?.setLayout(width, height)
        dialog.show()

        imageViewClub?.setOnClickListener {
            ActivityCompat.requestPermissions(
                this@ClubList,
                arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE),
                888
            )
        }

        btnUpdate.setOnClickListener {
            try {
                val imgView = imageViewClub
                if (imgView != null) {
                    dbHelperClub?.updateData(
                        position,
                        editName.text.toString().trim(),
                        editManager.text.toString().trim(),
                        editContact.text.toString().trim(),
                        ListClubs.imageViewToByte(imgView)
                    )
                }
                dialog.dismiss()
                Toast.makeText(applicationContext, "Update Successfull!!", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Log.e("Update error :", e.message ?: "")
            }
            updateClubList()
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        if (requestCode == 888) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                val intent = Intent(Intent.ACTION_PICK)
                intent.type = "image/*"
                startActivityForResult(intent, 888)
            } else {
                Toast.makeText(applicationContext, "You don't have permission to access File location", Toast.LENGTH_SHORT).show()
            }
            return
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        if (requestCode == 888 && resultCode == RESULT_OK && data != null) {
            val uri = data.data
            if (uri != null) {
                try {
                    val inputstream = contentResolver.openInputStream(uri)
                    val bitmap = BitmapFactory.decodeStream(inputstream)
                    imageViewClub?.setImageBitmap(bitmap)
                } catch (e: FileNotFoundException) {
                    e.printStackTrace()
                }
            }
        }
        super.onActivityResult(requestCode, resultCode, data)
    }
}
