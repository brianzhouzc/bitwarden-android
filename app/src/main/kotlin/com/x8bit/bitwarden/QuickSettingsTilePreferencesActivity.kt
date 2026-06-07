package com.x8bit.bitwarden

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import com.bitwarden.annotation.OmitFromCoverage
import com.bitwarden.ui.platform.util.validate

/**
 * Handles the long-press ("preferences") action for the app's Quick Settings tiles.
 *
 * The system launches this activity for any tile in the package. Every tile opens the app to the
 * vault, mirroring the My Vault tile's tap behavior; without this the OS falls back to the app's
 * system settings page.
 */
@OmitFromCoverage
class QuickSettingsTilePreferencesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        intent = intent.validate()
        super.onCreate(savedInstanceState)
        startActivity(
            Intent(this, MainActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                .setData("bitwarden://my_vault".toUri()),
        )
        finish()
    }
}
