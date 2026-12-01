package com.ruuha.bmscms

import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.support.v7.widget.RecyclerView
import android.widget.Button
import android.widget.Toast
import me.riddhimanadib.formmaster.helper.FormBuildHelper
import me.riddhimanadib.formmaster.model.FormElement
import me.riddhimanadib.formmaster.model.FormHeader
import me.riddhimanadib.formmaster.model.FormObject
import java.util.ArrayList

class EventCrud : AppCompatActivity() {

    private lateinit var mRecyclerView: RecyclerView
    private lateinit var mFormBuilder: FormBuildHelper
    private lateinit var saveBtn: Button
    private lateinit var deleteBtn: Button
    private var eventHelper: EventHelper? = null
    private var id: String? = null
    private var isForUpdate = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_crud_event)

        receiveData()
        initializeViews()
    }

    private fun initializeViews() {
        mRecyclerView = findViewById(R.id.newRecyclerView) as RecyclerView
        saveBtn = findViewById(R.id.newBtn) as Button
        deleteBtn = findViewById(R.id.deleteBtn) as Button

        deleteBtn.isEnabled = isForUpdate

        mFormBuilder = FormBuildHelper(this, mRecyclerView)

        val header = FormHeader.createInstance().setTitle("AVAILABLE EVENTS")
        val nameEditText = FormElement.createInstance()
            .setType(FormElement.TYPE_EDITTEXT_TEXT_SINGLELINE)
            .setTitle("Event")
            .setHint("Event Name....")
        val descEditText = FormElement.createInstance()
            .setType(FormElement.TYPE_EDITTEXT_TEXT_MULTILINE)
            .setTitle("Description")
            .setHint("Event Description....")
        val publishDate = FormElement.createInstance()
            .setType(FormElement.TYPE_PICKER_DATE)
            .setTitle("Event Date.....")

        val currentEvent = eventHelper
        if (isForUpdate && currentEvent != null) {
            nameEditText.setValue(currentEvent.name)
            descEditText.setValue(currentEvent.description)
            publishDate.setValue(currentEvent.date)
        }

        val formItems = ArrayList<FormObject>()
        formItems.add(header)
        formItems.add(nameEditText)
        formItems.add(descEditText)
        formItems.add(publishDate)

        mFormBuilder.addFormElements(formItems)
        mFormBuilder.refreshView()

        saveBtn.setOnClickListener {
            if (!isForUpdate) {
                val newEh = EventHelper()
                newEh.name = nameEditText.getValue()
                newEh.description = descEditText.getValue()
                newEh.date = publishDate.getValue()
                if (MyDataManager.add(newEh)) {
                    nameEditText.setValue("")
                    descEditText.setValue("")
                    publishDate.setValue("")
                    mFormBuilder.refreshView()
                    Toast.makeText(applicationContext, "Successfully Saved Data", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(applicationContext, "Unable To Insert data", Toast.LENGTH_SHORT).show()
                }
            } else {
                val ehToUpdate = eventHelper
                if (ehToUpdate != null) {
                    val newEvent = EventHelper()
                    newEvent.name = nameEditText.getValue()
                    newEvent.description = descEditText.getValue()
                    newEvent.date = publishDate.getValue()
                    val ehId = ehToUpdate.id
                    if (ehId != null && MyDataManager.update(ehId, newEvent)) {
                        Toast.makeText(applicationContext, "Updated Successfully", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(applicationContext, "Unable To Update", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(applicationContext, "Event list is Null.", Toast.LENGTH_SHORT).show()
                }
            }
        }

        deleteBtn.setOnClickListener {
            if (isForUpdate) {
                val ehToDelete = eventHelper
                if (ehToDelete != null) {
                    if (MyDataManager.delete(ehToDelete)) {
                        nameEditText.setValue("")
                        descEditText.setValue("")
                        publishDate.setValue("")
                        mFormBuilder.refreshView()

                        isForUpdate = false
                        deleteBtn.isEnabled = false
                        saveBtn.isEnabled = false
                        Toast.makeText(applicationContext, "Deleted Successfully.", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(applicationContext, "Unable To Delete", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    private fun receiveData() {
        try {
            val i = intent
            id = i.getStringExtra("KEY_EVENT")
            val currentId = id
            if (currentId == null) {
                isForUpdate = false
            } else {
                eventHelper = MyDataManager.find(currentId)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
