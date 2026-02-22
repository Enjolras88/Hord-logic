package com.example.hordboss;

import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;

public class HordBossModel extends SinglePartEntityModel<HordBossEntity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart torso;
    private final ModelPart leftUpperArm;
    private final ModelPart leftLowerArm;
    private final ModelPart rightUpperArm;
    private final ModelPart rightLowerArm;
    private final ModelPart leftUpperArmLowerPair;
    private final ModelPart leftLowerArmLowerPair;
    private final ModelPart rightUpperArmLowerPair;
    private final ModelPart rightLowerArmLowerPair;
    private final ModelPart leftUpperLeg;
    private final ModelPart leftLowerLeg;
    private final ModelPart rightUpperLeg;
    private final ModelPart rightLowerLeg;

    public HordBossModel(ModelPart root) {
        this.root = root;
        this.torso = root.getChild("torso");
        this.head = this.torso.getChild("head");

        this.leftUpperArm = this.torso.getChild("left_upper_arm");
        this.leftLowerArm = this.leftUpperArm.getChild("left_lower_arm");
        this.rightUpperArm = this.torso.getChild("right_upper_arm");
        this.rightLowerArm = this.rightUpperArm.getChild("right_lower_arm");

        this.leftUpperArmLowerPair = this.torso.getChild("left_upper_arm_lower_pair");
        this.leftLowerArmLowerPair = this.leftUpperArmLowerPair.getChild("left_lower_arm_lower_pair");
        this.rightUpperArmLowerPair = this.torso.getChild("right_upper_arm_lower_pair");
        this.rightLowerArmLowerPair = this.rightUpperArmLowerPair.getChild("right_lower_arm_lower_pair");

        this.leftUpperLeg = root.getChild("left_upper_leg");
        this.leftLowerLeg = this.leftUpperLeg.getChild("left_lower_leg");
        this.rightUpperLeg = root.getChild("right_upper_leg");
        this.rightLowerLeg = this.rightUpperLeg.getChild("right_lower_leg");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();

        ModelPartData torso = root.addChild(
                "torso",
                ModelPartBuilder.create()
                        .uv(16, 16).cuboid(-4.0F, -12.0F, -2.0F, 8.0F, 12.0F, 4.0F)
                        .uv(16, 32).cuboid(-3.5F, 0.0F, -1.75F, 7.0F, 6.0F, 3.5F),
                ModelTransform.pivot(0.0F, 6.0F, 0.0F)
        );

        torso.addChild(
                "head",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F)
                        .uv(32, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new net.minecraft.client.model.Dilation(0.25F)),
                ModelTransform.pivot(0.0F, -12.0F, 0.0F)
        );

        ModelPartData leftUpperArm = torso.addChild(
                "left_upper_arm",
                ModelPartBuilder.create().uv(40, 16).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F),
                ModelTransform.pivot(5.5F, -10.0F, 0.0F)
        );
        leftUpperArm.addChild(
                "left_lower_arm",
                ModelPartBuilder.create().uv(52, 16).cuboid(-1.25F, 0.0F, -1.25F, 3.0F, 6.0F, 3.0F),
                ModelTransform.pivot(0.0F, 6.0F, 0.0F)
        );

        ModelPartData rightUpperArm = torso.addChild(
                "right_upper_arm",
                ModelPartBuilder.create().uv(40, 16).mirrored().cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F),
                ModelTransform.pivot(-5.5F, -10.0F, 0.0F)
        );
        rightUpperArm.addChild(
                "right_lower_arm",
                ModelPartBuilder.create().uv(52, 16).mirrored().cuboid(-1.75F, 0.0F, -1.25F, 3.0F, 6.0F, 3.0F),
                ModelTransform.pivot(0.0F, 6.0F, 0.0F)
        );

        ModelPartData leftUpperArmLowerPair = torso.addChild(
                "left_upper_arm_lower_pair",
                ModelPartBuilder.create().uv(40, 26).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F),
                ModelTransform.pivot(5.25F, 0.0F, 0.0F)
        );
        leftUpperArmLowerPair.addChild(
                "left_lower_arm_lower_pair",
                ModelPartBuilder.create().uv(52, 26).cuboid(-1.25F, 0.0F, -1.25F, 3.0F, 6.0F, 3.0F),
                ModelTransform.pivot(0.0F, 6.0F, 0.0F)
        );

        ModelPartData rightUpperArmLowerPair = torso.addChild(
                "right_upper_arm_lower_pair",
                ModelPartBuilder.create().uv(40, 26).mirrored().cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F),
                ModelTransform.pivot(-5.25F, 0.0F, 0.0F)
        );
        rightUpperArmLowerPair.addChild(
                "right_lower_arm_lower_pair",
                ModelPartBuilder.create().uv(52, 26).mirrored().cuboid(-1.75F, 0.0F, -1.25F, 3.0F, 6.0F, 3.0F),
                ModelTransform.pivot(0.0F, 6.0F, 0.0F)
        );

        ModelPartData leftUpperLeg = root.addChild(
                "left_upper_leg",
                ModelPartBuilder.create().uv(0, 16).cuboid(-1.9F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F),
                ModelTransform.pivot(2.0F, 12.0F, 0.0F)
        );
        leftUpperLeg.addChild(
                "left_lower_leg",
                ModelPartBuilder.create().uv(0, 26).cuboid(-1.6F, 0.0F, -1.8F, 3.0F, 6.0F, 3.0F),
                ModelTransform.pivot(0.0F, 6.0F, 0.0F)
        );

        ModelPartData rightUpperLeg = root.addChild(
                "right_upper_leg",
                ModelPartBuilder.create().uv(0, 16).mirrored().cuboid(-2.1F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F),
                ModelTransform.pivot(-2.0F, 12.0F, 0.0F)
        );
        rightUpperLeg.addChild(
                "right_lower_leg",
                ModelPartBuilder.create().uv(0, 26).mirrored().cuboid(-1.4F, 0.0F, -1.8F, 3.0F, 6.0F, 3.0F),
                ModelTransform.pivot(0.0F, 6.0F, 0.0F)
        );

        return TexturedModelData.of(modelData, 128, 128);
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }

    @Override
    public void setAngles(
            HordBossEntity entity,
            float limbAngle,
            float limbDistance,
            float animationProgress,
            float headYaw,
            float headPitch
    ) {
        this.head.yaw = headYaw * 0.017453292F;
        this.head.pitch = headPitch * 0.017453292F;

        float walk = limbAngle * 0.6662F;
        float walkAmount = Math.min(limbDistance, 1.0F);
        float idle = animationProgress * 0.08F;
        float leftCycle = -MathHelper.cos(walk) * walkAmount;
        float rightCycle = -MathHelper.cos(walk + (float) Math.PI) * walkAmount;

        float leftUpperPitch = leftCycle * 0.95F;
        float rightUpperPitch = rightCycle * 0.95F;
        this.leftUpperLeg.pitch = leftUpperPitch;
        this.rightUpperLeg.pitch = rightUpperPitch;
        this.leftUpperLeg.roll = MathHelper.cos(idle) * 0.025F;
        this.rightUpperLeg.roll = -MathHelper.cos(idle) * 0.025F;

        float leftKneeLiftBend = Math.max(0.0F, -leftUpperPitch) * 1.05F;
        float rightKneeLiftBend = Math.max(0.0F, -rightUpperPitch) * 1.05F;
        float leftKneeStanceBend = Math.max(0.0F, leftUpperPitch) * 0.30F;
        float rightKneeStanceBend = Math.max(0.0F, rightUpperPitch) * 0.30F;
        this.leftLowerLeg.pitch = 0.12F + leftKneeLiftBend + leftKneeStanceBend;
        this.rightLowerLeg.pitch = 0.12F + rightKneeLiftBend + rightKneeStanceBend;

        setArmPose(
                this.leftUpperArm,
                this.leftLowerArm,
                0.65F,
                0.25F,
                rightCycle * 0.45F,
                idle
        );
        setArmPose(
                this.rightUpperArm,
                this.rightLowerArm,
                0.65F,
                -0.25F,
                leftCycle * 0.45F,
                idle + 1.0F
        );
        setArmPose(
                this.leftUpperArmLowerPair,
                this.leftLowerArmLowerPair,
                0.95F,
                0.20F,
                rightCycle * 0.32F + MathHelper.sin(walk + 0.6F) * 0.08F * walkAmount,
                idle + 0.7F
        );
        setArmPose(
                this.rightUpperArmLowerPair,
                this.rightLowerArmLowerPair,
                0.95F,
                -0.20F,
                leftCycle * 0.32F + MathHelper.sin(walk + (float) Math.PI + 0.6F) * 0.08F * walkAmount,
                idle + 1.7F
        );

        if (this.handSwingProgress > 0.0F) {
            float swing = MathHelper.sin(MathHelper.sqrt(this.handSwingProgress) * (float) Math.PI);
            this.leftUpperArm.pitch -= swing * 0.35F;
            this.rightUpperArm.pitch -= swing * 0.35F;
            this.leftLowerArm.pitch += swing * 0.30F;
            this.rightLowerArm.pitch += swing * 0.30F;
        }
    }

    private static void setArmPose(
            ModelPart upperArm,
            ModelPart lowerArm,
            float basePitch,
            float baseYaw,
            float swing,
            float idle
    ) {
        upperArm.pitch = basePitch + swing;
        upperArm.yaw = baseYaw;
        upperArm.roll = MathHelper.sin(idle) * 0.06F;

        lowerArm.pitch = 0.85F + Math.max(0.0F, -swing) * 0.75F;
        lowerArm.yaw = baseYaw * 0.3F;
        lowerArm.roll = upperArm.roll * 0.4F;
    }
}
