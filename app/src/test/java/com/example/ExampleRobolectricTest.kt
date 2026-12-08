package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.catalog.TeluguStoryCatalog
import com.example.security.VipPassVerifier
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `app name matches Katha FM`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Katha FM", appName)
    }

    @Test
    fun `vip passcode verification works accurately`() {
        assertTrue(VipPassVerifier.verify("9392125582"))
        assertTrue(VipPassVerifier.verify(" 9392125582 "))
        assertFalse(VipPassVerifier.verify("0000000000"))
        assertFalse(VipPassVerifier.verify(""))
    }

    @Test
    fun `catalog contains telugu stories with episodes`() {
        assertTrue(TeluguStoryCatalog.stories.size >= 8)
        assertTrue(TeluguStoryCatalog.stories.all { it.episodes.isNotEmpty() })
    }
}
