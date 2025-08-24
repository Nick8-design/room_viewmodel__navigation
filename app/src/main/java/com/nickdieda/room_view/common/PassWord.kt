package com.nickdieda.room_view.common

import android.os.Build
import androidx.annotation.RequiresApi
import java.security.SecureRandom
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec
import java.util.Base64

fun hashPassword(password: String ): String {
    val spec = PBEKeySpec(password.toCharArray(), ByteArray(16), 65536, 128)
    val factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1")
    val hash = factory.generateSecret(spec).encoded
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        Base64.getEncoder().encodeToString(hash)
    } else {
        android.util.Base64.encodeToString(hash, android.util.Base64.DEFAULT)
    }
}

