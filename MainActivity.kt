package com.example.split6

import android.app.Activity
import android.app.ActivityOptions
import android.content.Intent
import android.graphics.Rect
import android.os.Bundle

class MainActivity : Activity() {
    private val apps = listOf(
        "com.google.android.gm", "com.google.android.apps.magazines",
        "com.google.android.calendar", "com.google.android.apps.photos",
        "com.google.android.keep", "com.google.android.apps.youtube.music"
    )

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        val dm = resources.displayMetrics
        val cols = 2; val rows = 3
        val w = dm.widthPixels / cols; val h = dm.heightPixels / rows
        apps.forEachIndexed { i, pkg ->
            val intent = packageManager.getLaunchIntentForPackage(pkg) ?: return@forEachIndexed
            val l = (i % cols) * w; val t = (i / cols) * h
            val opt = ActivityOptions.makeBasic().setLaunchBounds(Rect(l, t, l + w, t + h))
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_MULTIPLE_TASK)
            startActivity(intent, opt.toBundle())
        }
        finish()
    }
}
