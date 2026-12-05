package com.dls.jalsanit

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import com.dls.jalsanit.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val usedBackupPin = intent.getBooleanExtra(UnlockActivity.EXTRA_USED_BACKUP_PIN, false)

        binding.topAppBar.setNavigationOnClickListener {
            binding.drawerLayout.openDrawer(GravityCompat.START)
        }

        if (usedBackupPin) {
            Toast.makeText(this, "Unlocked with backup PIN", Toast.LENGTH_SHORT).show()
        }

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_shield -> {
                    Toast.makeText(this, "Shield active", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_scanner -> {
                    Toast.makeText(this, "Scanner ready", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_vault -> {
                    Toast.makeText(this, "Vault ready", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_logs -> {
                    Toast.makeText(this, "Logs ready", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }
    }
}
