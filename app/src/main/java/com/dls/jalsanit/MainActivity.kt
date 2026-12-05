package com.dls.jalsanit

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.dls.jalsanit.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var securityEngine: SecurityEngine

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        securityEngine = SecurityEngine(this)
        val usedBackupPin = intent.getBooleanExtra(UnlockActivity.EXTRA_USED_BACKUP_PIN, false)

        updateSection(R.id.nav_shield, usedBackupPin)

        binding.bottomNav.setOnItemSelectedListener { item ->
            updateSection(item.itemId, usedBackupPin)
            true
        }
    }

    private fun updateSection(itemId: Int, usedBackupPin: Boolean) {
        val anonId = securityEngine.getAnonymousId()
        val backupNote = if (usedBackupPin) " (Backup PIN used)" else ""

        when (itemId) {
            R.id.nav_shield -> {
                binding.tvSectionTitle.text = "Shield$backupNote"
                binding.tvSectionSubtitle.text = "Active ID: $anonId"
            }
            R.id.nav_scanner -> {
                binding.tvSectionTitle.text = "Scanner$backupNote"
                binding.tvSectionSubtitle.text = "Offline scan ready • $anonId"
            }
            R.id.nav_vault -> {
                binding.tvSectionTitle.text = "Vault$backupNote"
                binding.tvSectionSubtitle.text = "Protected storage • $anonId"
            }
            R.id.nav_logs -> {
                binding.tvSectionTitle.text = "Logs$backupNote"
                binding.tvSectionSubtitle.text = "Local security events • $anonId"
            }
        }
    }
}
