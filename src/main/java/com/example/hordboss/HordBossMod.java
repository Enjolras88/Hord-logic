package com.example.hordboss;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HordBossMod implements ModInitializer {
    public static final String MOD_ID = "hordboss";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final EntityType<HordBossEntity> HORD_BOSS = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(MOD_ID, "hord_boss"),
            EntityType.Builder.create(HordBossEntity::new, SpawnGroup.MONSTER)
                    .setDimensions(0.9F, 3.0F)
                    .maxTrackingRange(8)
                    .build("hord_boss")
    );

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(HORD_BOSS, HordBossEntity.createHordBossAttributes());
        LOGGER.info("I have loaded.");
    }
}
