package com.example.hceaccess

import android.nfc.cardemulation.HostApduService
import android.os.Bundle
import android.util.Log
import java.nio.charset.StandardCharsets

class AccessCardService : HostApduService() {

    companion object {
        private const val TAG = "HCE_ACCESS"

        // Este es el identificador lógico de tu credencial.
        // NO cambia entre lecturas, reinicios ni reinstancias del servicio.
        // Cámbialo por el valor que quieras usar en tu sistema.
        const val FIXED_CARD_ID = "A1B2C3D4"

        // AID configurado también en res/xml/apduservice.xml
        private val SELECT_APDU = hexToBytes("00A4040007F001020304050600")

        // Comando propio: 80 CA 00 00 00
        // El lector lo envía después de seleccionar el AID.
        private val GET_ID_APDU = hexToBytes("80CA000000")

        private val SW_OK = hexToBytes("9000")
        private val SW_NOT_FOUND = hexToBytes("6A82")
        private val SW_INS_NOT_SUPPORTED = hexToBytes("6D00")

        private fun hexToBytes(hex: String): ByteArray {
            val clean = hex.replace(" ", "")
            return ByteArray(clean.length / 2) { i ->
                clean.substring(i * 2, i * 2 + 2).toInt(16).toByte()
            }
        }
    }

    override fun processCommandApdu(commandApdu: ByteArray?, extras: Bundle?): ByteArray {
        if (commandApdu == null) return SW_INS_NOT_SUPPORTED

        Log.d(TAG, "APDU RX: ${commandApdu.toHex()}")

        return when {
            commandApdu.contentEquals(SELECT_APDU) -> {
                Log.d(TAG, "AID seleccionado")
                SW_OK
            }

            commandApdu.contentEquals(GET_ID_APDU) -> {
                // Devuelve el ID estable como texto ASCII + 90 00
                val idBytes = FIXED_CARD_ID.toByteArray(StandardCharsets.US_ASCII)
                idBytes + SW_OK
            }

            else -> {
                Log.d(TAG, "Comando no soportado")
                SW_INS_NOT_SUPPORTED
            }
        }
    }

    override fun onDeactivated(reason: Int) {
        Log.d(TAG, "HCE desactivado. Motivo: $reason")
    }

    private fun ByteArray.toHex(): String =
        joinToString("") { "%02X".format(it.toInt() and 0xFF) }
}
