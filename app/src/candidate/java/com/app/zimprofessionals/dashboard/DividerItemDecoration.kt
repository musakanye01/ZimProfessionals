package com.app.zimprofessionals.dashboard

import android.content.Context
import android.graphics.Canvas
import android.graphics.drawable.Drawable
import androidx.core.content.withStyledAttributes
import androidx.recyclerview.widget.RecyclerView

class DividerItemDecoration(context: Context) : RecyclerView.ItemDecoration() {

    private val attrs = IntArray(1) { android.R.attr.listDivider };

    private var divider: Drawable? = null

    init {
        context.withStyledAttributes(0, attrs) {
            divider = getDrawable(0);
        }
    }

    override fun onDraw(c: Canvas, parent: RecyclerView, state: RecyclerView.State) {
        val left = parent.paddingLeft
        val right = parent.width - parent.paddingRight
        val childCount = parent.childCount

        for (i in 0 until childCount) {
            val child = parent.getChildAt(i)

            val params = child.layoutParams as RecyclerView.LayoutParams
            val top = child.bottom + params.bottomMargin
            val bottom = top + divider!!.intrinsicHeight

            divider?.setBounds(left, top, right, bottom)
            divider?.draw(c)
        }
    }
}

