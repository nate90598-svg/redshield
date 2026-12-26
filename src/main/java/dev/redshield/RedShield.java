package dev.redshield;

import dev.redshield.mixin.PropertiesAccessor;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.resources.Identifier;

public class RedShield implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        PropertiesAccessor.redshield$idMapper().put(
                Identifier.fromNamespaceAndPath("redshield", "disabled"), DisabledProperty.CODEC);
    }
}
