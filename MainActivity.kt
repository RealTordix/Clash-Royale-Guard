package com.crguard.launcher

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var statusText: TextView
    private lateinit var errorText: TextView
    private lateinit var confirmCheck: CheckBox
    private lateinit var enterButton: Button

    companion object {
        private const val GAME_PACKAGE = "com.supercell.clashroyale"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusText = findViewById(R.id.statusText)
        errorText = findViewById(R.id.errorText)
        confirmCheck = findViewById(R.id.confirmCheck)
        enterButton = findViewById(R.id.enterButton)
        val vpnButton: Button = findViewById(R.id.vpnSettingsButton)
        val cancelButton: Button = findViewById(R.id.cancelButton)

        enterButton.isEnabled = false
        confirmCheck.setOnCheckedChangeListener { _, checked ->
            enterButton.isEnabled = checked
        }

        enterButton.setOnClickListener { launchGame() }

        vpnButton.setOnClickListener {
            try {
                startActivity(Intent(Settings.ACTION_VPN_SETTINGS))
            } catch (e: ActivityNotFoundException) {
                showError(getString(R.string.error_vpn_settings))
            }
        }

        cancelButton.setOnClickListener { finishAndRemoveTask() }
    }

    override fun onResume() {
        super.onResume()
        updateVpnStatus()
    }

    private fun isVpnActive(): Boolean {
        val cm = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        @Suppress("DEPRECATION")
        return cm.allNetworks.any { network ->
            cm.getNetworkCapabilities(network)
                ?.hasTransport(NetworkCapabilities.TRANSPORT_VPN) == true
        }
    }

    private fun updateVpnStatus() {
        if (isVpnActive()) {
            statusText.text = getString(R.string.vpn_active)
            statusText.setBackgroundColor(Color.parseColor("#2E7D32"))
        } else {
            statusText.text = getString(R.string.vpn_inactive)
            statusText.setBackgroundColor(Color.parseColor("#C62828"))
        }
    }

    private fun launchGame() {
        val intent = packageManager.getLaunchIntentForPackage(GAME_PACKAGE)
        if (intent == null) {
            showError(getString(R.string.error_game_not_found))
            return
        }
        errorText.visibility = TextView.GONE
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        startActivity(intent)
        finishAndRemoveTask()
    }

    private fun showError(message: String) {
        errorText.text = message
        errorText.visibility = TextView.VISIBLE
    }
}
