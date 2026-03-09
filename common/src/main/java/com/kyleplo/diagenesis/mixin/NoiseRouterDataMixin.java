package com.kyleplo.diagenesis.mixin;

import org.spongepowered.asm.mixin.Mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;

import net.minecraft.core.HolderGetter;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.DensityFunctions;
import net.minecraft.world.level.levelgen.NoiseRouter;
import net.minecraft.world.level.levelgen.NoiseRouterData;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

@Mixin(NoiseRouterData.class)
public class NoiseRouterDataMixin {
    @WrapMethod(method = "overworld")
    private static NoiseRouter overworldWrapper(HolderGetter<DensityFunction> holderGetter, HolderGetter<NormalNoise.NoiseParameters> holderGetter2, boolean bl, boolean bl2, Operation<NoiseRouter> original) {
        NoiseRouter noiseRouter = original.call(holderGetter, holderGetter2, bl, bl2);

        return new NoiseRouter(
            noiseRouter.barrierNoise(),
            noiseRouter.fluidLevelFloodednessNoise(),
            noiseRouter.fluidLevelSpreadNoise(),
            noiseRouter.lavaNoise(),
            noiseRouter.temperature(),
            noiseRouter.vegetation(),
            noiseRouter.continents(),
            noiseRouter.erosion(),
            noiseRouter.depth(),
            noiseRouter.ridges(),
            noiseRouter.preliminarySurfaceLevel(),
            noiseRouter.finalDensity(),
            DensityFunctions.interpolated(DensityFunctions.noise(holderGetter2.getOrThrow(Noises.ORE_VEININESS), 1.5, 1.5)),
            DensityFunctions.add(
                DensityFunctions.constant(-0.08),
                DensityFunctions.max(
                    DensityFunctions.interpolated(DensityFunctions.noise(holderGetter2.getOrThrow(Noises.ORE_VEIN_A), 4, 4)),
                    DensityFunctions.interpolated(DensityFunctions.noise(holderGetter2.getOrThrow(Noises.ORE_VEIN_B), 4, 4))
                )
            ),
            noiseRouter.veinGap()
        );
    }
}
