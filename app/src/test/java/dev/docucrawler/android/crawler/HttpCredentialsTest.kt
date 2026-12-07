package dev.docucrawler.android.crawler

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HttpCredentialsTest {
    private val creds = HttpCredentials("example.org", null, "u", "p", "https", 443)

    @Test fun exactOrigin() = assertTrue(creds.appliesTo("https", "example.org", 443))
    @Test fun wwwIgnored() = assertTrue(creds.appliesTo("https", "www.example.org", 443))
    @Test fun differentPort() = assertFalse(creds.appliesTo("https", "example.org", 8443))
    @Test fun differentScheme() = assertFalse(creds.appliesTo("http", "example.org", 443))
    @Test fun differentHost() = assertFalse(creds.appliesTo("https", "notexample.org", 443))
    @Test fun unknownOriginChecksHostOnly() =
        assertTrue(HttpCredentials("example.org", null, "u", "p").appliesTo("http", "example.org", 8080))
}
