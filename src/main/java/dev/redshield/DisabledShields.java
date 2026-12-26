package dev.redshield;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;

/** Remembers which other players just had their shield disabled. */
public final class DisabledShields {
    private static final long DURATION_MS = 5000; // vanilla axe disable
    private static final Map<UUID, Long> UNTIL = new HashMap<>();

    public static void onBreakSound(ClientLevel level, double x, double y, double z) {
        Player closest = null;
        double best = 4.0;
        for (Player player : level.players()) {
            double d = player.distanceToSqr(x, y, z);
            if (d < best && player.isHolding(Items.SHIELD)) {
                best = d;
                closest = player;
            }
        }
        if (closest != null) {
            UNTIL.put(closest.getUUID(), System.currentTimeMillis() + DURATION_MS);
        }
    }

    public static boolean isMarked(UUID id) {
        Long until = UNTIL.get(id);
        return until != null && System.currentTimeMillis() < until;
    }
}
