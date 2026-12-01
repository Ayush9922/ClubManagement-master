package br.com.bloder.magic.view

import android.content.Context
import android.graphics.Color
import android.util.AttributeSet
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.ruuha.bmscms.R

class MagicButton @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private var clickListener: OnClickListener? = null
    private val iconView: ImageView
    private val hideTextView: TextView

    init {
        val layout = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(16, 16, 16, 16)
        }

        iconView = ImageView(context)
        hideTextView = TextView(context).apply {
            visibility = View.GONE
        }

        if (attrs != null) {
            val a = context.obtainStyledAttributes(attrs, R.styleable.MagicButton)
            val icon = a.getDrawable(R.styleable.MagicButton_button_icon)
            val hideText = a.getString(R.styleable.MagicButton_hide_text)
            val expandableColor = a.getColor(R.styleable.MagicButton_expandable_area_color, Color.BLUE)
            a.recycle()

            if (icon != null) {
                iconView.setImageDrawable(icon)
            }
            if (hideText != null) {
                hideTextView.text = hideText
            }
            layout.setBackgroundColor(expandableColor)
        }

        layout.addView(iconView)
        layout.addView(hideTextView)
        addView(layout)

        setOnClickListener { v ->
            if (hideTextView.visibility == View.GONE) {
                hideTextView.visibility = View.VISIBLE
            } else {
                hideTextView.visibility = View.GONE
            }
            clickListener?.onClick(v)
        }
    }

    fun setMagicButtonClickListener(listener: OnClickListener) {
        this.clickListener = listener
    }
}
