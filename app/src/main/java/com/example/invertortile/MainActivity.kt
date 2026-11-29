package com.example.invertortile

import android.app.Activity
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val enabled = try {
            Settings.Secure.getInt(contentResolver, "accessibility_display_inversion_enabled", 0) == 1
        } catch (e: Settings.SettingNotFoundException) {
            false
        }

        val newState = if (enabled) 0 else 1
        Settings.Secure.putInt(contentResolver, "accessibility_display_inversion_enabled", newState)

        Toast.makeText(
            this,
            if (newState == 1) "Inverted Mode ON" else "Inverted Mode OFF",
            Toast.LENGTH_SHORT
        ).show()

        finish()
    }
}