package com.example.hordboss;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;

public class HordBossRenderer extends MobEntityRenderer<HordBossEntity, HordBossModel> {
    private static final Identifier TEXTURE = new Identifier(HordBossMod.MOD_ID, "textures/entity/hord_boss.png");
    private static final float MODEL_SCALE = 3.0F / 1.95F;

    public HordBossRenderer(EntityRendererFactory.Context context) {
        super(context, new HordBossModel(context.getPart(HordBossClient.HORD_BOSS_LAYER)), 0.7F * MODEL_SCALE);
    }

    @Override
    public Identifier getTexture(HordBossEntity entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(HordBossEntity hordBossEntity, MatrixStack matrixStack, float f) {
        matrixStack.scale(MODEL_SCALE, MODEL_SCALE, MODEL_SCALE);
        super.scale(hordBossEntity, matrixStack, f);
    }
}
