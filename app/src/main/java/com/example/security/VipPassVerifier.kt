package com.example.security

import java.security.MessageDigest

/**
 * Verifies the VIP All-Access unlock passcode using a salted SHA-256 digest
 * and constant-time comparison so the raw passcode is never stored in plaintext.
 */
object VipPassVerifier {
    private const val SALT = "katha_fm_vip_v1:"
    private const val EXPECTED_DIGEST_HEX =
        "5030c087b57c36cbf1c34ff13845291606acd570ec5ce6c74df62213e72e0f96"

    fun verify(inputPassword: String): Boolean {
        val sanitized = inputPassword.trim()
        if (sanitized.isEmpty()) return false
        val digest = MessageDigest.getInstance("SHA-256")
            .digest((SALT + sanitized).toByteArray(Charsets.UTF_8))
        val expected = hexToBytes(EXPECTED_DIGEST_HEX)
        return MessageDigest.isEqual(digest, expected)
    }

    private fun hexToBytes(hex: String): ByteArray {
        val len = hex.length
        val out = ByteArray(len / 2)
        var i = 0
        while (i < len) {
            out[i / 2] = ((Character.digit(hex[i], 16) shl 4) +
                Character.digit(hex[i + 1], 16)).toByte()
            i += 2
        }
        return out
    }
}
