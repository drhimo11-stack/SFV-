package com.shield.app.pin

import android.content.Context
import android.util.Base64
import java.security.MessageDigest
import java.security.SecureRandom
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec
import kotlin.math.min

class PinManager(context: Context) {
    private val preferences = context.getSharedPreferences("shield_pin", Context.MODE_PRIVATE)
    private val aux = context.getSharedPreferences("shield_pin_aux", Context.MODE_PRIVATE)
    private val random = SecureRandom()

    private fun hash(pin: String, salt: ByteArray): ByteArray {
        val spec = PBEKeySpec(pin.toCharArray(), salt, 100_000, 256)
        return try {
            SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                .generateSecret(spec)
                .encoded
        } finally {
            spec.clearPassword()
        }
    }

    fun hasPin(): Boolean = preferences.contains("hash")

    fun setPin(pin: String) {
        require(pin.length in 4..8 && pin.all(Char::isDigit))
        val salt = ByteArray(16)
        random.nextBytes(salt)
        preferences.edit()
            .putString("salt", Base64.encodeToString(salt, Base64.NO_WRAP))
            .putString("hash", Base64.encodeToString(hash(pin, salt), Base64.NO_WRAP))
            .apply()
        aux.edit().clear().apply()
    }

    fun verify(pin: String): Boolean {
        val now = System.currentTimeMillis()
        val lockedUntil = aux.getLong("lockedUntil", 0L)
        if (now < lockedUntil) return false

        val saltText = preferences.getString("salt", null) ?: return false
        val hashText = preferences.getString("hash", null) ?: return false
        val salt = runCatching { Base64.decode(saltText, Base64.NO_WRAP) }.getOrNull() ?: return false
        val expected = runCatching { Base64.decode(hashText, Base64.NO_WRAP) }.getOrNull() ?: return false
        val actual = hash(pin, salt)
        val valid = MessageDigest.isEqual(actual, expected)

        if (valid) {
            aux.edit().putInt("attempts", 0).putLong("lockedUntil", 0L).apply()
        } else {
            val attempts = aux.getInt("attempts", 0) + 1
            val nextLock = if (attempts >= 5) now + backoff(attempts) else 0L
            aux.edit()
                .putInt("attempts", attempts)
                .putLong("lockedUntil", nextLock)
                .apply()
        }
        return valid
    }

    private fun backoff(attempts: Int): Long {
        val minutes = min(60L, 1L shl (attempts - 5).coerceAtMost(6))
        return minutes * 60_000L
    }

    fun attemptsRemaining(): Int =
        (5 - aux.getInt("attempts", 0)).coerceAtLeast(0)

    fun lockedUntil(): Long = aux.getLong("lockedUntil", 0L)
}
