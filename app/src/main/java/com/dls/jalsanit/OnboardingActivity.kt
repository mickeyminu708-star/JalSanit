package com.dls.jalsanit

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.dls.jalsanit.databinding.ActivityOnboardingBinding

class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding
    private lateinit var securityEngine: SecurityEngine

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        securityEngine = SecurityEngine(this)
        if (securityEngine.isSetupComplete()) {
            startActivity(Intent(this, UnlockActivity::class.java))
            finish()
            return
        }

        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvAnonIdPreview.text = securityEngine.getAnonymousId()

        binding.btnSaveSetup.setOnClickListener {
            val primaryPin = binding.etPrimaryPin.text?.toString().orEmpty()
            val backupPin = binding.etBackupPin.text?.toString().orEmpty()

            val validationError = securityEngine.validatePins(primaryPin, backupPin)
            if (validationError != null) {
                Toast.makeText(this, validationError, Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            securityEngine.saveSetup(primaryPin, backupPin)
            Toast.makeText(this, "Setup saved offline.", Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, UnlockActivity::class.java))
            finish()
        }
    }
}
