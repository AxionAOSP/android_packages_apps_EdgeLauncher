package com.android.edge.bar

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View

class SidelineView(context: Context) : View(context) {

    private var lightContent = false
    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
    }

    init {
        excludeFromScreenshots()
    }

    fun setLightContent(light: Boolean) {
        if (lightContent == light) return
        lightContent = light
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        if (w <= 0f || h <= 0f) return

        val barWidth = w * 85.4f / 1024f
        val barHeight = h * 853.4f / 1024f
        val left = (w - barWidth) / 2f
        val top = h * 85.3f / 1024f
        val right = left + barWidth
        val bottom = top + barHeight
        val radius = barWidth / 2f

        fillPaint.color = if (lightContent) 0xFF1C1C1E.toInt() else Color.WHITE
        strokePaint.color = if (lightContent) 0x40FFFFFF else 0x40000000
        strokePaint.strokeWidth = (barWidth * 0.14f).coerceAtLeast(1f)

        canvas.drawRoundRect(left, top, right, bottom, radius, radius, fillPaint)
        canvas.drawRoundRect(left, top, right, bottom, radius, radius, strokePaint)
    }
}
