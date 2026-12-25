package app.morphe.extension;

/**
 * Test-only entitlement fixture for apps whose source/code the developer controls.
 *
 * This class does not intercept Google Play Billing, alter purchase tokens, or
 * change server-side subscription state. The host app must call it only from
 * its own debug/test entitlement provider.
 */
public final class DebugEntitlementOverride {
    private DebugEntitlementOverride() {}

    public enum Tier {
        FREE,
        PREMIUM,
        PRO
    }

    /**
     * Returns the requested fixture tier only when both safeguards are true.
     * In production, pass false for both flags and use the real entitlement
     * result from the app's billing/backend implementation.
     */
    public static Tier resolve(
            boolean debugBuild,
            boolean developerOptIn,
            Tier requestedTier,
            Tier productionTier
    ) {
        if (debugBuild && developerOptIn && requestedTier != null) {
            return requestedTier;
        }
        return productionTier == null ? Tier.FREE : productionTier;
    }
}
