package com.shield.app.lock

import android.content.Context
import android.util.Base64
import java.nio.charset.StandardCharsets
import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec
import javax.crypto.spec.PBEParameterSpec

class LockManager(private val context: Context) {
    private val lock = context.getSharedPreferences("shield_lock", Context.MODE_PRIVATE)
    private val aux = context.getSharedPreferences("shield_lock_aux", Context.MODE_PRIVATE)
    private val secret = "Shield-local-key".toCharArray()
    private val graceMs = 60_000L

    private fun key(salt: ByteArray) =
        SecretKeyFactory.getInstance("PBEWithMD5AndDES")
            .generateSecret(PBEKeySpec(secret, salt, 1000))

    private fun crypt(value: String, salt: ByteArray, mode: Int): String {
        val cipher = Cipher.getInstance("PBEWithMD5AndDES")
        cipher.init(mode, key(salt), PBEParameterSpec(salt, 1000))
        return if (mode == Cipher.ENCRYPT_MODE) {
            Base64.encodeToString(
                cipher.doFinal(value.toByteArray(StandardCharsets.UTF_8)),
                Base64.NO_WRAP
            )
        } else {
            String(
                cipher.doFinal(Base64.decode(value, Base64.NO_WRAP)),
                StandardCharsets.UTF_8
            )
        }
    }

    private fun salt(): ByteArray {
        val existing = aux.getString("salt", null)
        if (existing != null) {
            return Base64.decode(existing, Base64.NO_WRAP)
        }
        val generated = ByteArray(16)
        SecureRandom().nextBytes(generated)
        aux.edit()
            .putString("salt", Base64.encodeToString(generated, Base64.NO_WRAP))
            .apply()
        return generated
    }

    @Synchronized
    fun start(days: Int) {
        val safeDays = days.coerceIn(1, 365)
        val now = System.currentTimeMillis()
        val end = now + safeDays.toLong() * 86_400_000L
        val currentSalt = salt()
        lock.edit()
            .putString("end", crypt(end.toString(), currentSalt, Cipher.ENCRYPT_MODE))
            .apply()
        aux.edit().putLong("lastSeen", now).apply()
    }

    @Synchronized
    fun end(): Long {
        val encrypted = lock.getString("end", null) ?: return 0L
        val currentSalt = salt()
        var end = runCatching {
            crypt(encrypted, currentSalt, Cipher.DECRYPT_MODE).toLong()
        }.getOrDefault(0L)

        val now = System.currentTimeMillis()
        val lastSeen = aux.getLong("lastSeen", now)

        if (now + graceMs < lastSeen) {
            val jump = lastSeen - now
            end += jump
            lock.edit()
                .putString("end", crypt(end.toString(), currentSalt, Cipher.ENCRYPT_MODE))
                .apply()
        }

        aux.edit().putLong("lastSeen", maxOf(now, lastSeen)).apply()
        return end
    }

    fun active(): Boolean = end() > System.currentTimeMillis()

    fun remainingText(): String {
        val milliseconds = (end() - System.currentTimeMillis()).coerceAtLeast(0L)
        val totalSeconds = milliseconds / 1000L
        val days = totalSeconds / 86_400L
        val hours = (totalSeconds % 86_400L) / 3_600L
        val minutes = (totalSeconds % 3_600L) / 60L
        return "${days}d ${hours}h ${minutes}m"
    }
}
