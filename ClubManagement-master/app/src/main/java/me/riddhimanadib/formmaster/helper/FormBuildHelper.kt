package me.riddhimanadib.formmaster.helper

import android.app.DatePickerDialog
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.support.v7.widget.LinearLayoutManager
import android.support.v7.widget.RecyclerView
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import me.riddhimanadib.formmaster.model.FormElement
import me.riddhimanadib.formmaster.model.FormHeader
import me.riddhimanadib.formmaster.model.FormObject
import java.util.ArrayList
import java.util.Calendar

class FormBuildHelper(
    private val mContext: Context,
    private val mRecyclerView: RecyclerView
) {
    private val mFormObjects: MutableList<FormObject> = ArrayList()
    private val mAdapter: FormAdapter

    init {
        this.mRecyclerView.layoutManager = LinearLayoutManager(mContext)
        this.mAdapter = FormAdapter()
        this.mRecyclerView.adapter = mAdapter
    }

    fun addFormElements(formItems: List<FormObject>?) {
        this.mFormObjects.clear()
        if (formItems != null) {
            this.mFormObjects.addAll(formItems)
        }
    }

    fun refreshView() {
        mAdapter.notifyDataSetChanged()
    }

    private inner class FormAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

        override fun getItemViewType(position: Int): Int {
            return if (mFormObjects[position] is FormHeader) TYPE_HEADER else TYPE_ELEMENT
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
            return if (viewType == TYPE_HEADER) {
                val tv = TextView(mContext).apply {
                    setPadding(32, 32, 32, 16)
                    textSize = 18f
                    setTypeface(null, Typeface.BOLD)
                }
                HeaderViewHolder(tv)
            } else {
                val layout = LinearLayout(mContext).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding(32, 16, 32, 16)
                }
                val titleTv = TextView(mContext).apply {
                    textSize = 14f
                    setTextColor(Color.GRAY)
                }
                val editText = EditText(mContext).apply {
                    textSize = 16f
                }
                layout.addView(titleTv)
                layout.addView(editText)
                ElementViewHolder(layout, titleTv, editText)
            }
        }

        override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
            val obj = mFormObjects[position]
            if (holder is HeaderViewHolder && obj is FormHeader) {
                holder.titleTv.text = obj.title
            } else if (holder is ElementViewHolder && obj is FormElement) {
                holder.titleTv.text = obj.title
                holder.editText.hint = obj.hint
                holder.editText.setText(obj.getValue())

                if (obj.type == FormElement.TYPE_EDITTEXT_TEXT_MULTILINE) {
                    holder.editText.setSingleLine(false)
                    holder.editText.maxLines = 4
                } else if (obj.type == FormElement.TYPE_PICKER_DATE) {
                    holder.editText.isFocusable = false
                    holder.editText.isClickable = true
                    holder.editText.setOnClickListener {
                        val c = Calendar.getInstance()
                        val dpd = DatePickerDialog(
                            mContext,
                            { _, year, month, dayOfMonth ->
                                val dateStr = "$dayOfMonth/${month + 1}/$year"
                                obj.setValue(dateStr)
                                holder.editText.setText(dateStr)
                            },
                            c.get(Calendar.YEAR),
                            c.get(Calendar.MONTH),
                            c.get(Calendar.DAY_OF_MONTH)
                        )
                        dpd.show()
                    }
                } else {
                    holder.editText.setSingleLine(true)
                }

                holder.editText.addTextChangedListener(object : TextWatcher {
                    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                        obj.setValue(s?.toString() ?: "")
                    }
                    override fun afterTextChanged(s: Editable?) {}
                })
            }
        }

        override fun getItemCount(): Int = mFormObjects.size
    }

    private class HeaderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titleTv: TextView = itemView as TextView
    }

    private class ElementViewHolder(
        itemView: View,
        val titleTv: TextView,
        val editText: EditText
    ) : RecyclerView.ViewHolder(itemView)

    companion object {
        private const val TYPE_HEADER = 0
        private const val TYPE_ELEMENT = 1
    }
}
