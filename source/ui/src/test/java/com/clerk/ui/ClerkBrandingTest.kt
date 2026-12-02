package com.clerk.ui

import com.clerk.api.sso.OAuthProvider
import com.clerk.ui.auth.AuthStartViewHelper
import com.clerk.ui.auth.FixedAuthStartConfig
import com.clerk.ui.auth.SocialProviderFilteredAuthStartConfig
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Test

class ClerkBrandingTest {
  private val instance = listOf(OAuthProvider.APPLE, OAuthProvider.GITHUB, OAuthProvider.GOOGLE)

  @After
  fun tearDown() {
    ClerkBranding.appName = null
  }

  @Test
  fun everySocialProviderShowsByDefault() {
    assertEquals(instance, SocialProviderVisibility().visible(instance))
  }

  @Test
  fun hidingAllLeavesNone() {
    assertEquals(
      emptyList<OAuthProvider>(),
      SocialProviderVisibility(hidesAll = true).visible(instance),
    )
  }

  @Test
  fun hidingSomeLeavesTheOthers() {
    val visibility = SocialProviderVisibility(hidden = setOf("oauth_apple", "oauth_google"))
    assertEquals(listOf(OAuthProvider.GITHUB), visibility.visible(instance))
  }

  @Test
  fun theStartScreenOffersOnlyTheVisibleProviders() {
    val config =
      SocialProviderFilteredAuthStartConfig(
        FixedAuthStartConfig(
          enabledFirstFactorAttributes = listOf("email_address"),
          authenticatableSocialProviders = instance,
        ),
        SocialProviderVisibility(hidesAll = true),
      )
    val helper = AuthStartViewHelper(config)
    assertEquals(emptyList<OAuthProvider>(), helper.authenticatableSocialProviders)
    assertEquals(false, helper.showOrDivider)
  }

  @Test
  fun theAppNameReplacesTheInstanceName() {
    ClerkBranding.appName = "MyApp"
    assertEquals("MyApp", brandedApplicationName)
  }
}
