package com.ruuha.bmscms

import android.content.Context
import android.graphics.BitmapFactory
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import java.util.ArrayList

class ClubListAdapter(
    private val context: Context,
    private val layout: Int,
    private val clublist: ArrayList<CustomClubInflate>
) : BaseAdapter() {

    override fun getCount(): Int = clublist.size

    override fun getItem(position: Int): Any = clublist[position]

    override fun getItemId(position: Int): Long = position.toLong()

    private class ViewHolder {
        var imageview: ImageView? = null
        var txtname: TextView? = null
        var txtcm: TextView? = null
        var txtcontact: TextView? = null
    }

    override fun getView(position: Int, view: View?, viewGroup: ViewGroup?): View {
        var row = view
        val holder: ViewHolder

        if (row == null) {
            holder = ViewHolder()
            val inflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
            row = inflater.inflate(layout, null)

            holder.txtname = row.findViewById(R.id.namedisplay) as TextView
            holder.txtcm = row.findViewById(R.id.cmdisplay) as TextView
            holder.txtcontact = row.findViewById(R.id.contactDisplay) as TextView
            holder.imageview = row.findViewById(R.id.imageView2) as ImageView
            row.tag = holder
        } else {
            holder = row.tag as ViewHolder
        }

        val customClubInflate = clublist[position]
        holder.txtname?.text = customClubInflate.name
        holder.txtcm?.text = customClubInflate.c_manager
        holder.txtcontact?.text = customClubInflate.contact

        val photo = customClubInflate.image
        if (photo != null) {
            val bitmap = BitmapFactory.decodeByteArray(photo, 0, photo.size)
            holder.imageview?.setImageBitmap(bitmap)
        }

        return row!!
    }
}
