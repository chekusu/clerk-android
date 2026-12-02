package com.clerk.ui

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import com.clerk.api.Clerk
import com.clerk.api.sso.OAuthProvider

/**
 * chekusu fork: the name Clerk's screens show. Several apps can share one Clerk instance; set
 * [appName] to the app's own name and it replaces the instance's application name on every screen
 * ("Continue to MyApp").
 */
public object ClerkBranding {
  @Volatile public var appName: String? = null
}

/** The app's name when it set one, else the instance's. */
internal val brandedApplicationName: String?
  get() = ClerkBranding.appName ?: Clerk.applicationName

/**
 * chekusu fork: which social sign-ins AuthView offers. An app that draws its own social buttons
 * hides them all, or only the ones it already shows (Clerk strategies such as `oauth_google`).
 */
@Immutable
internal data class SocialProviderVisibility(
  val hidesAll: Boolean = false,
  val hidden: Set<String> = emptySet(),
) {
  fun visible(providers: List<OAuthProvider>): List<OAuthProvider> =
    if (hidesAll) emptyList() else providers.filter { it.strategy !in hidden }
}

internal val LocalSocialProviderVisibility = staticCompositionLocalOf { SocialProviderVisibility() }
