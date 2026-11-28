package uk.foreverserver.pathways;

import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

/**
 * Bosses are always fightable. The eye drops from the kill ({@link BossEyes}); unlocking the eye node only
 * lets you set that eye in the ancient portal. Damage is never refused here.
 */
public final class BossGuard {
    private BossGuard() {}

    public static void reset() {}

    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        // No-op: kills always count for the eye drop; the node gates portal use only.
    }
}
