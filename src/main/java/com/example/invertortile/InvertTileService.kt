package com.example.invertortile

import android.service.quicksettings.TileService
import android.widget.RemoteViews
import android.provider.Settings.Secure
import android.content.ContentResolver
import android.os.Build

class InvertTileService : TileService() {

    private var isInverted = false

    override fun onClick() {
        toggleInversion()
    }

    private fun toggleInversion() {
        val contentResolver: ContentResolver = applicationContext.contentResolver

        if (isInverted) {
            // Turn off inversion
            Secure.putInt(contentResolver, "color_invert", 0)
            isInverted = false
            updateTile(false)
        } else {
            // Turn on inversion
            Secure.putInt(contentResolver, "color_invert", 1)
            isInverted = true
            updateTile(true)
        }
    }

    private fun updateTile(isOn: Boolean) {
        val views = RemoteViews(packageName, R.layout.tile_invert)

        if (isOn) {
            views.setTextViewText(R.id.tile_label, getString(R.string.tile_invert_on))
            views.setInt(R.id.tile_container, "setBackgroundColor", 0xFFFFFFFF)
        } else {
            views.setTextViewText(R.id.tile_label, getString(R.string.tile_invert_off))
            views.setInt(R.id.tile_container, "setBackgroundColor", 0xFF000000)
        }

        pushUpdate(views)
    }

    override fun onStartListening() {
        super.onStartListening()
        // Initial state check
        val contentResolver: ContentResolver = applicationContext.contentResolver
        val currentState = Secure.getInt(contentResolver, "color_invert", 0)
        isInverted = currentState == 1
        updateTile(isInverted)
    }

    override fun onStopListening() {
        super.onStopListening()
    }
}