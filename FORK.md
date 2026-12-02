# This fork

A fork of [clerk/clerk-android](https://github.com/clerk/clerk-android) for Chekusu's apps, which share one Clerk
instance and draw their own social sign-in buttons. It changes only which name and social buttons the prebuilt UI
shows. The sign-in logic, the Frontend API calls and `source/api` are upstream's.

## What changes

- **Product branding.** Set `ClerkBranding.appName` to the app's own name; it replaces the instance's application name
  on every screen ("Continue to MyApp"). Pass the app's icon with AuthView's `logo`.
- **The app's own social buttons.** `AuthView(hidesSocialProviders = true)` leaves the social buttons out, for an app
  that shows its own and opens AuthView from a "Sign in with email or phone" link.
  `AuthView(hiddenSocialProviders = setOf("oauth_google"))` leaves out only the providers the app already shows and
  lists the rest.

```kotlin
ClerkBranding.appName = "MyApp"

AuthView(
  logo = { Image(painterResource(R.mipmap.ic_launcher), null) },
  hidesSocialProviders = true,
)
```

## Branches and versions

`chekusu/<upstream version>` starts at upstream's tag (`v1.5.1`) and carries this fork's commits. Releases are tagged
`<upstream version>-chekusu.N`, for example `1.5.1-chekusu.1`. Only `source/ui` changes, so an app takes the fork's
`clerk-android-ui` with upstream's `clerk-android-api` of the same version.

## Taking upstream changes

Start `chekusu/<new version>` at upstream's new tag, cherry-pick this fork's commits, run
`./gradlew :source:ui:testDebugUnitTest`, and tag the result.
