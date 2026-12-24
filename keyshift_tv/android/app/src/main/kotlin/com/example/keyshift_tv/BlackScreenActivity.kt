package com.example.keyshift_tv

import android.app.Activity
import android.os.Bundle
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager

class BlackScreenActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Keep screen on and make it black
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        window.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND)
        window.setDimAmount(1.0f)
        // Make the background black
        window.setBackgroundDrawableResource(android.R.color.black)
        // Don't intercept touches - let the underlying app receive them
        window.addFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL)
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        // If volume button, let it pass through to control volume
        if (keyCode == KeyEvent.KEYCODE_VOLUME_UP || keyCode == KeyEvent.KEYCODE_VOLUME_DOWN) {
            return true // Let system handle volume
        }
        // For any other key, finish the black screen and return to normal app
        finish()
        return true
    }

    override fun onTouchEvent(event: MotionEvent?): Boolean {
        // For touch events, always finish the black screen
        // (touch is not a volume control action)
        finish()
        return true
    }
}
