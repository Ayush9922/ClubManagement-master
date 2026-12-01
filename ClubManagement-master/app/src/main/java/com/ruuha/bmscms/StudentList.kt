package com.ruuha.bmscms

import android.content.Intent
import android.os.AsyncTask
import android.os.Bundle
import android.support.v4.view.MenuItemCompat
import android.support.v7.app.AppCompatActivity
import android.support.v7.widget.DefaultItemAnimator
import android.support.v7.widget.LinearLayoutManager
import android.support.v7.widget.RecyclerView
import android.support.v7.widget.SearchView
import android.support.v7.widget.Toolbar
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import java.util.ArrayList

class StudentList : AppCompatActivity(), SearchView.OnQueryTextListener {

    private val activity: AppCompatActivity = this
    private lateinit var recyclerViewBeneficiary: RecyclerView
    private lateinit var listStudentGetterSetter: ArrayList<StudentGetterSetter>
    private lateinit var studentRecyclerAdapter: StudentRecyclerAdapter
    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_beneficiary_list)
        val toolbar = findViewById(R.id.toolbar) as Toolbar
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        initViews()
        initObjects()

        val intentThatStartedThisActivity = intent
        if (intentThatStartedThisActivity.hasExtra("USN") || intentThatStartedThisActivity.hasExtra("NAME")) {
            val extras = intent.extras
            if (extras != null) {
                val email = extras.getString("EMAIL")
                val branch = extras.getString("BRANCH")
                val club = extras.getString("CLUB")
                val contact = extras.getString("CONTACT")
            }
        }

        recyclerViewBeneficiary.setOnLongClickListener {
            Toast.makeText(activity, "Cannot Delete I", Toast.LENGTH_SHORT).show()
            true
        }
    }

    private fun initViews() {
        recyclerViewBeneficiary = findViewById(R.id.recyclerViewBeneficiary) as RecyclerView
    }

    private fun initObjects() {
        listStudentGetterSetter = ArrayList()
        studentRecyclerAdapter = StudentRecyclerAdapter(listStudentGetterSetter, this)

        val mLayoutManager: RecyclerView.LayoutManager = LinearLayoutManager(applicationContext)
        recyclerViewBeneficiary.layoutManager = mLayoutManager
        recyclerViewBeneficiary.itemAnimator = DefaultItemAnimator()
        recyclerViewBeneficiary.setHasFixedSize(true)
        recyclerViewBeneficiary.adapter = studentRecyclerAdapter
        databaseHelper = DatabaseHelper(activity)

        getDataFromSQLite()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.beneficiary_search, menu)
        val search = menu.findItem(R.id.search)
        val searchView = MenuItemCompat.getActionView(search) as SearchView
        searchView.setOnQueryTextListener(this)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return super.onOptionsItemSelected(item)
    }

    override fun onQueryTextSubmit(query: String): Boolean {
        return false
    }

    override fun onQueryTextChange(newText: String): Boolean {
        val lowerText = newText.toLowerCase()
        val newList = ArrayList<StudentGetterSetter>()
        for (studentGetterSetter in listStudentGetterSetter) {
            val name = studentGetterSetter.name?.toLowerCase() ?: ""
            val usn = studentGetterSetter.usn?.toLowerCase() ?: ""
            if (name.contains(lowerText) || usn.contains(lowerText)) {
                newList.add(studentGetterSetter)
            }
        }
        studentRecyclerAdapter.setFilter(newList)
        return true
    }

    private fun getDataFromSQLite() {
        object : AsyncTask<Void, Void, Void>() {
            override fun doInBackground(vararg params: Void): Void? {
                try {
                    listStudentGetterSetter.clear()
                    listStudentGetterSetter.addAll(databaseHelper.allBeneficiary)
                } catch (e: Exception) {
                    Log.e("Error message :", e.message ?: "")
                }
                return null
            }

            override fun onPostExecute(aVoid: Void?) {
                super.onPostExecute(aVoid)
                studentRecyclerAdapter.notifyDataSetChanged()
            }
        }.execute()
    }
}
