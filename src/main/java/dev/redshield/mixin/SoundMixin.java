package dev.redshield.mixin;

import dev.redshield.DisabledShields;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class SoundMixin {
    @Inject(method = "handleSoundEvent", at = @At("TAIL"))
    private void redshield$onSound(ClientboundSoundPacket packet, CallbackInfo ci) {
        Minecraft client = Minecraft.getInstance();
        if (client.level == null) {
            return;
        }
        if (packet.getSound().value().location().toString().equals("minecraft:item.shield.break")) {
            DisabledShields.onBreakSound(client.level, packet.getX(), packet.getY(), packet.getZ());
        }
    }
}
