package com.example.invertortile

import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.provider.Settings
import android.util.Log

class InvertTileService : TileService() {

    companion object {
        private const val TAG = "InvertTileService"
        private const val KEY_INVERSION = "accessibility_display_inversion_enabled"
    }

    override fun onClick() {
        super.onClick()
        toggleInversion()
    }

    override fun onStartListening() {
        super.onStartListening()
        updateTile()
    }

    private fun isInversionEnabled(): Boolean {
        return try {
            Settings.Secure.getInt(contentResolver, KEY_INVERSION, 0) == 1
        } catch (e: Settings.SettingNotFoundException) {
            Log.e(TAG, "Setting not found", e)
            false
        }
    }

    private fun toggleInversion() {
        val enabled = isInversionEnabled()
        Settings.Secure.putInt(contentResolver, KEY_INVERSION, if (enabled) 0 else 1)
        updateTile()
    }

    private fun updateTile() {
        val tile = qsTile ?: return
        val enabled = isInversionEnabled()

        tile.state = if (enabled) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        tile.label = if (enabled) "Invert On" else "Invert Off"
        tile.contentDescription = if (enabled) "Inverted mode is on" else "Inverted mode is off"
        tile.updateTile()
    }
}