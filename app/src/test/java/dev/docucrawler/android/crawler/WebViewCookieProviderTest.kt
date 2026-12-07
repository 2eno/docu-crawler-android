package dev.docucrawler.android.crawler

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WebViewCookieProviderTest {
    private fun m(h: String, d: String) = WebViewCookieProvider.hostMatches(h, d)

    @Test fun exactHost() = assertTrue(m("evil.com", "evil.com"))
    @Test fun caseInsensitive() = assertTrue(m("Wiki.EVIL.com", "evil.COM"))
    @Test fun realSubdomain() = assertTrue(m("wiki.evil.com", "evil.com"))
    @Test fun leadingDotDomain() = assertTrue(m("wiki.evil.com", ".evil.com"))
    @Test fun lookalikeSuffixRejected() = assertFalse(m("notevil.com", "evil.com"))
    @Test fun parentDomainRejected() = assertFalse(m("evil.com", "wiki.evil.com"))
    @Test fun emptyDomainRejected() = assertFalse(m("evil.com", ""))
}
