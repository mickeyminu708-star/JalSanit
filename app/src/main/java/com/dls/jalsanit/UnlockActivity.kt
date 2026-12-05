package com.dls.jalsanit

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.dls.jalsanit.databinding.ActivityUnlockBinding

class UnlockActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUnlockBinding
    private lateinit var securityEngine: SecurityEngine

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        securityEngine = SecurityEngine(this)
        if (!securityEngine.isSetupComplete()) {
            startActivity(Intent(this, OnboardingActivity::class.java))
            finish()
            return
        }

        binding = ActivityUnlockBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvUnlockAnonId.text = "ID: ${securityEngine.getAnonymousId()}"

        val activeCooldown = securityEngine.remainingCooldownSeconds()
        if (activeCooldown > 0L) {
            binding.tvUnlockStatus.text = "Cooldown: ${activeCooldown}s"
        }

        binding.btnUnlock.setOnClickListener {
            val enteredPin = binding.etUnlockPin.text?.toString()?.trim().orEmpty()
            when (val result = securityEngine.verifyPin(enteredPin)) {
                is SecurityEngine.UnlockResult.Unlocked -> {
                    val intent = Intent(this, MainActivity::class.java)
                    intent.putExtra(EXTRA_USED_BACKUP_PIN, result.usedBackup)
                    startActivity(intent)
                    finish()
                }
                is SecurityEngine.UnlockResult.Failed -> {
                    binding.tvUnlockStatus.text = "Attempts left: ${result.attemptsLeftBeforeCooldown}"
                }
                is SecurityEngine.UnlockResult.CooldownActive -> {
                    binding.tvUnlockStatus.text = "Wait ${result.secondsRemaining}s"
                }
            }
        }
    }

    companion object {
        const val EXTRA_USED_BACKUP_PIN = "extra_used_backup_pin"
    }
}
