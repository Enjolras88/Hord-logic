package com.example.hordboss;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class HordBossClient implements ClientModInitializer {
    public static final EntityModelLayer HORD_BOSS_LAYER = new EntityModelLayer(
            new Identifier(HordBossMod.MOD_ID, "hord_boss"),
            "main"
    );

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(HORD_BOSS_LAYER, HordBossModel::getTexturedModelData);
        EntityRendererRegistry.register(HordBossMod.HORD_BOSS, HordBossRenderer::new);
        HordBossMod.LOGGER.info("Hord Boss client initialized.");
    }
}
