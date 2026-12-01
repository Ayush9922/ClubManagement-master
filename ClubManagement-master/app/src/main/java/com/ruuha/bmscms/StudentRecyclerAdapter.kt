package com.ruuha.bmscms

import android.content.Context
import android.support.v7.widget.AppCompatTextView
import android.support.v7.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import java.util.ArrayList

class StudentRecyclerAdapter(
    private var listStudentGetterSetter: ArrayList<StudentGetterSetter>,
    private val mContext: Context
) : RecyclerView.Adapter<StudentRecyclerAdapter.BeneficiaryViewHolder>() {

    inner class BeneficiaryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textViewUsn: AppCompatTextView = view.findViewById(R.id.textViewUsn) as AppCompatTextView
        val textViewName: AppCompatTextView = view.findViewById(R.id.textViewName) as AppCompatTextView
        val textViewBranch: AppCompatTextView = view.findViewById(R.id.textViewBranch) as AppCompatTextView
        val textViewEmail: AppCompatTextView = view.findViewById(R.id.textViewEmail) as AppCompatTextView
        val textViewClub: AppCompatTextView = view.findViewById(R.id.textViewClub) as AppCompatTextView
        val textViewContact: AppCompatTextView = view.findViewById(R.id.textViewContact) as AppCompatTextView
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BeneficiaryViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_beneficiary_recycler, parent, false)
        return BeneficiaryViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: BeneficiaryViewHolder, position: Int) {
        val student = listStudentGetterSetter[position]
        holder.textViewUsn.text = student.usn
        holder.textViewName.text = student.name
        holder.textViewEmail.text = student.email
        holder.textViewBranch.text = student.branch
        holder.textViewClub.text = student.club
        holder.textViewContact.text = student.contact
    }

    override fun getItemCount(): Int = listStudentGetterSetter.size

    fun setFilter(newList: ArrayList<StudentGetterSetter>) {
        listStudentGetterSetter = ArrayList()
        listStudentGetterSetter.addAll(newList)
        notifyDataSetChanged()
    }
}
