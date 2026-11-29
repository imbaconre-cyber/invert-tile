package com.example.invertortile

import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.provider.Settings

class InvertTileService : TileService() {

    companion object {
        private const val KEY_INVERSION = "accessibility_display_inversion_enabled"
    }

    private fun currentState(): Boolean = try {
        Settings.Secure.getInt(contentResolver, KEY_INVERSION, 0) == 1
    } catch (e: Settings.SettingNotFoundException) {
        false
    }

    override fun onClick() {
        super.onClick()
        val enabled = currentState()
        Settings.Secure.putInt(contentResolver, KEY_INVERSION, if (enabled) 0 else 1)
        refreshTile(!enabled)
    }

    override fun onStartListening() {
        super.onStartListening()
        refreshTile(currentState())
    }

    private fun refreshTile(enabled: Boolean) {
        qsTile?.let { tile ->
            tile.state = if (enabled) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
            tile.label = if (enabled) "Invert On" else "Invert Off"
            tile.updateTile()
        }
    }
}