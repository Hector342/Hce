package com.example.hceaccess

import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val status = findViewById<TextView>(R.id.txtStatus)
        val id = findViewById<TextView>(R.id.txtCardId)

        id.text = AccessCardService.FIXED_CARD_ID

        val pm = packageManager
        val hasNfc = pm.hasSystemFeature(PackageManager.FEATURE_NFC)
        val hasHce = pm.hasSystemFeature(PackageManager.FEATURE_NFC_HOST_CARD_EMULATION)

        status.text = when {
            !hasNfc -> "Este teléfono no tiene NFC."
            !hasHce -> "Este teléfono tiene NFC, pero no soporta HCE."
            else -> "HCE disponible. Activa NFC y acerca el teléfono al lector."
        }
    }
}
