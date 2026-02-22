package com.example.hordboss.mixin;

import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ZombieEntity.class)
public abstract class ZombieEntityMixin extends HostileEntity {
    protected ZombieEntityMixin(net.minecraft.entity.EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
    }

    @Inject(method = "initGoals", at = @At("TAIL"))
    private void hordboss$initGoals(CallbackInfo ci) {
        // TODO:
        // Add/replace goals here for:
        // 1. Detect Hord Boss markers.
        // 2. Follow boss with pathfinding (terrain-aware).
        // 3. Keep follower ring distance logic.
        //
        // Datapacks cannot modify these goals directly in 1.20.1.
        // This mixin is where we now do that in code.
    }
}
