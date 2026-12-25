# Debug subscription entitlement fixture

This bundle helper is for **apps you own or are authorized to test**. It is not
a universal subscription unlocker and does not bypass Google Play Billing,
receipt validation, license checks, or a service's server-side entitlement API.

## What it provides

`app.morphe.extension.DebugEntitlementOverride` is a small deterministic
fixture for a developer-owned app's debug/test entitlement provider. It can
represent FREE, PREMIUM, or PRO in local UI and feature-gating tests, but only
when both the build is a debug build and an explicit developer opt-in is set.

## Integration

In your app's own entitlement provider, call the helper only in the debug
implementation. Keep the release implementation connected to your normal
billing/backend entitlement source.

```java
DebugEntitlementOverride.Tier tier =
    DebugEntitlementOverride.resolve(
        BuildConfig.DEBUG,
        debugPremiumFixtureEnabled,
        DebugEntitlementOverride.Tier.PREMIUM,
        realEntitlementTier
    );
```

Do not expose the opt-in through a production UI or remote configuration.
Add a release-build test asserting that `BuildConfig.DEBUG` is false and
that the production provider ignores the fixture. Server-authoritative
features still require a valid server-side test account or sandbox purchase.

## Compatibility

This is a reusable test utility, not an automatic patch for arbitrary APKs.
Subscription implementations differ by app, and apps that validate access on
their servers cannot be made premium by a local client-side fixture.
