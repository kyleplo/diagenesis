package com.kyleplo.diagenesis.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration.TargetBlockState;

@Mixin(OreFeature.class)
public class OreFeatureMixin {
    @Inject(method = "doPlace", at = @At(value = "HEAD"), cancellable = true)
    private void doPlace(
            final WorldGenLevel level,
            final RandomSource random,
            final OreConfiguration config,
            final double x0,
            final double x1,
            final double z0,
            final double z1,
            final double y0,
            final double y1,
            final int xStart,
            final int yStart,
            final int zStart,
            final int sizeXZ,
            final int sizeY,
            CallbackInfoReturnable<Boolean> ci) {
        boolean generatesVeins = level.getLevel().dimension().identifier().getPath().equals(BuiltinDimensionTypes.OVERWORLD.identifier().getPath()) || level.getLevel().dimension().identifier().getPath().equals(BuiltinDimensionTypes.OVERWORLD_CAVES.identifier().getPath());
        boolean hasModdedBlock = false;

        for (TargetBlockState blockState : config.targetStates) {
            if (!blockState.state.getBlock().getDescriptionId().startsWith("block.minecraft.")) {
                hasModdedBlock = true;
                break;
            }
        }

        if (generatesVeins && !hasModdedBlock) {
            ci.setReturnValue(true);
            ci.cancel();
        }
    }
}
