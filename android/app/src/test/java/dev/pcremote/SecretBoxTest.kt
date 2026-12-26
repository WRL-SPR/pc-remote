package dev.pcremote

import javax.crypto.KeyGenerator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SecretBoxTest {
    private fun newKey() = KeyGenerator.getInstance("AES").apply { init(256) }.generateKey()

    @Test
    fun opensOnlyWithTheSameKey() {
        val key = newKey()
        val sealed = SecretBox.seal("공유기 비밀번호!") { key }!!
        assertEquals("공유기 비밀번호!", SecretBox.open(sealed) { key })
        assertNotEquals(sealed, SecretBox.seal("공유기 비밀번호!") { key })
        assertNull(SecretBox.open(sealed) { newKey() })
        assertNull(SecretBox.open("not sealed") { key })
    }

    @Test
    fun keystoreFailureIsReported() {
        assertNull(SecretBox.seal("pw") { error("keystore unavailable") })
    }
}
