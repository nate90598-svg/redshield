package dev.redshield;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public record DisabledProperty() implements ConditionalItemModelProperty {
    public static final MapCodec<DisabledProperty> CODEC = MapCodec.unit(new DisabledProperty());

    @Override
    public boolean get(ItemStack stack, ClientLevel level, LivingEntity entity, int seed, ItemDisplayContext context) {
        if (!(entity instanceof Player player)) {
            return false;
        }
        if (player == Minecraft.getInstance().player) {
            return player.getCooldowns().isOnCooldown(stack);
        }
        return DisabledShields.isMarked(player.getUUID());
    }

    @Override
    public MapCodec<DisabledProperty> type() {
        return CODEC;
    }
}
