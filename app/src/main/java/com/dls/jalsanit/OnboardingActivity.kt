package com.dls.jalsanit

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.dls.jalsanit.databinding.ActivityOnboardingBinding
import java.util.UUID

class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("jalsanit_prefs", Context.MODE_PRIVATE)
        if (prefs.getBoolean("setup_complete", false)) {
            startActivity(Intent(this, UnlockActivity::class.java))
            finish()
            return
        }

        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val anonId = prefs.getString("anon_id", null) ?: run {
            val generated = "JLS-" + UUID.randomUUID().toString().take(6).uppercase()
            prefs.edit().putString("anon_id", generated).apply()
            generated
        }
        binding.tvAnonIdPreview.text = "ID: $anonId"

        binding.btnSaveSetup.setOnClickListener {
            val primaryPin = binding.etPrimaryPin.text?.toString()?.trim().orEmpty()
            val backupPin = binding.etBackupPin.text?.toString()?.trim().orEmpty()

            val pinRegex = Regex("^\\d{3,4}$")
            if (!pinRegex.matches(primaryPin) || !pinRegex.matches(backupPin)) {
                Toast.makeText(
                    this,
                    "Primary and Backup PIN must be 3 to 4 digits.",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            if (primaryPin == backupPin) {
                Toast.makeText(
                    this,
                    "Primary PIN and Backup PIN must be different.",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            prefs.edit()
                .putString("primary_pin", primaryPin)
                .putString("backup_pin", backupPin)
                .putBoolean("setup_complete", true)
                .apply()

            Toast.makeText(this, "Setup saved offline.", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, UnlockActivity::class.java))
            finish()
        }
    }
}
