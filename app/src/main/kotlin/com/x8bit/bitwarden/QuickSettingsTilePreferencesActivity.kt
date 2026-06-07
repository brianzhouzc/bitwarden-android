package com.x8bit.bitwarden

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import com.bitwarden.annotation.OmitFromCoverage
import com.bitwarden.ui.platform.util.validate
import com.x8bit.bitwarden.data.platform.repository.SettingsRepository
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/**
 * Handles the long-press ("preferences") action for the app's Quick Settings tiles.
 *
 * The system launches this activity for any tile in the package. When the "hold to open vault"
 * setting is enabled, every tile opens the app to the vault, mirroring the My Vault tile's tap
 * behavior; when it is disabled, the OS default of opening the app's system settings page is
 * restored.
 */
@AndroidEntryPoint
@OmitFromCoverage
class QuickSettingsTilePreferencesActivity : AppCompatActivity() {
    @Inject
    lateinit var settingsRepository: SettingsRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        intent = intent.validate()
        super.onCreate(savedInstanceState)
        val targetIntent = if (settingsRepository.isQuickTilesHoldToOpenVaultEnabled) {
            Intent(this, MainActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                .setData("bitwarden://my_vault".toUri())
        } else {
            Intent(
                Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                Uri.fromParts("package", packageName, null),
            )
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        startActivity(targetIntent)
        finish()
    }
}
