package com.android.edge.bar

import android.view.SurfaceControl
import android.view.View
import android.view.ViewRootImpl

private class SkipScreenshotCallback(private val view: View) : ViewRootImpl.SurfaceChangedCallback {
    override fun surfaceCreated(t: SurfaceControl.Transaction) = apply(t)

    override fun surfaceReplaced(t: SurfaceControl.Transaction) = apply(t)

    override fun surfaceDestroyed() {}

    private fun apply(t: SurfaceControl.Transaction) {
        val surfaceControl = view.viewRootImpl?.surfaceControl ?: return
        if (surfaceControl.isValid) {
            t.setSkipScreenshot(surfaceControl, true)
        }
    }
}

private fun applySkipScreenshotNow(view: View) {
    val surfaceControl = view.viewRootImpl?.surfaceControl ?: return
    if (!surfaceControl.isValid) return
    SurfaceControl.Transaction().use { transaction ->
        transaction.setSkipScreenshot(surfaceControl, true)
        transaction.apply()
    }
}

fun View.excludeFromScreenshots() {
    val callback = SkipScreenshotCallback(this)
    addOnAttachStateChangeListener(object : View.OnAttachStateChangeListener {
        override fun onViewAttachedToWindow(v: View) {
            v.viewRootImpl?.addSurfaceChangedCallback(callback)
            applySkipScreenshotNow(v)
        }

        override fun onViewDetachedFromWindow(v: View) {
            v.viewRootImpl?.removeSurfaceChangedCallback(callback)
        }
    })
    if (isAttachedToWindow) {
        viewRootImpl?.addSurfaceChangedCallback(callback)
        applySkipScreenshotNow(this)
    }
}
