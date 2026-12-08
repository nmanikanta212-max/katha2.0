package com.example

import com.example.data.catalog.TeluguStoryCatalog
import com.example.security.VipPassVerifier
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun vipPasscodeVerification_acceptsValidCodeAndRejectsInvalid() {
        assertTrue(VipPassVerifier.verify("9392125582"))
        assertTrue(VipPassVerifier.verify(" 9392125582 "))
        assertFalse(VipPassVerifier.verify("9392125581"))
        assertFalse(VipPassVerifier.verify(""))
    }

    @Test
    fun catalog_containsTeluguStoriesWithEpisodes() {
        assertTrue(TeluguStoryCatalog.stories.size >= 8)
        assertTrue(TeluguStoryCatalog.stories.all { it.episodes.isNotEmpty() })
    }
}
