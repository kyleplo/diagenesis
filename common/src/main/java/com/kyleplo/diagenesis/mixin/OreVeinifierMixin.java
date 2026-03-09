package com.kyleplo.diagenesis.mixin;

import java.util.ArrayList;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.kyleplo.diagenesis.VeinType;

import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.world.level.levelgen.OreVeinifier;
import net.minecraft.world.level.levelgen.PositionalRandomFactory;
import net.minecraft.world.level.levelgen.DensityFunction.FunctionContext;
import net.minecraft.SharedConstants;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseChunk.BlockStateFiller;

@Mixin(OreVeinifier.class)
public class OreVeinifierMixin {
    private static ArrayList<VeinType> veinTypes = VeinType.getWeightedVeinTypes();

    @Inject(method = "create", at = @At(value = "HEAD"), cancellable = true)
    private static void create(
            final DensityFunction veinToggle,
            final DensityFunction veinRidged,
            final DensityFunction veinGap,
            final PositionalRandomFactory oreVeinsPositionalRandomFactory,
            CallbackInfoReturnable<BlockStateFiller> ci) {
        BlockState defaultState = SharedConstants.DEBUG_ORE_VEINS ? Blocks.AIR.defaultBlockState() : null;
        ci.setReturnValue((FunctionContext context) -> {
            double oreVeininessNoiseValue = veinToggle.compute(context);

            int posY = context.blockY();
            VeinType veinType = VeinType.COAL;
            for (int i = 0; i < veinTypes.size(); i++) {
                VeinType type = veinTypes.get(Math.abs(i + (int) (oreVeininessNoiseValue * veinTypes.size())) % veinTypes.size());
                if (type.canPlace(posY)) {
                    veinType = type;
                    break;
                }
            }

            double veininessRidged = Math.abs(oreVeininessNoiseValue);
            int distanceFromTop = veinType.maxY - posY;
            int distanceFromBottom = posY - veinType.minY;
            if (distanceFromBottom >= 0 && distanceFromTop >= 0) {
                int distanceFromEdge = Math.min(distanceFromTop, distanceFromBottom);
                double edgeRoundoff = Mth.clampedMap((double) distanceFromEdge, 0.0, 20.0, -0.2, 0.0);
                if (veininessRidged + edgeRoundoff < 0.0F) {
                    return veininessRidged + edgeRoundoff < 0.9F ? defaultState : veinType.filler;
                } else {
                    RandomSource positionalRandom = oreVeinsPositionalRandomFactory.at(context.blockX(), posY,
                            context.blockZ());
                    if (positionalRandom.nextFloat() > 0.8F) {
                        return defaultState;
                    } else if (veinRidged.compute(context) >= 0.3) {
                        return defaultState;
                    } else {
                        double richness = Mth.clampedMap(veininessRidged, 0.4F, 0.6F, veinType.richnessMin, veinType.richnessMax);
                        if (positionalRandom.nextFloat() < richness && veinGap.compute(context) > 0.3F) {
                            return positionalRandom.nextFloat() < 0.02F ? veinType.rawOreBlock : (posY > 0 ? veinType.ore : veinType.deepslateOre);
                        } else {
                            return SharedConstants.DEBUG_ORE_VEINS ? Blocks.OAK_BUTTON.defaultBlockState()
                                    : veinType.filler;
                        }
                    }
                }
            } else {
                return defaultState;
            }
        });
        ci.cancel();
    }
}
