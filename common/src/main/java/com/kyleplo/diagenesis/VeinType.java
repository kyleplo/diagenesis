package com.kyleplo.diagenesis;

import java.util.ArrayList;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public enum VeinType {
    COPPER(Blocks.COPPER_ORE.defaultBlockState(), Blocks.DEEPSLATE_COPPER_ORE.defaultBlockState(), Blocks.RAW_COPPER_BLOCK.defaultBlockState(), Blocks.GRANITE.defaultBlockState(), 0, 50, 0.1F, 0.25F, 12),
    IRON(Blocks.IRON_ORE.defaultBlockState(), Blocks.DEEPSLATE_IRON_ORE.defaultBlockState(), Blocks.RAW_IRON_BLOCK.defaultBlockState(), Blocks.TUFF.defaultBlockState(), -60, 60, 0.05F, 0.2F, 10),
    COAL(Blocks.COAL_ORE.defaultBlockState(), Blocks.DEEPSLATE_COAL_ORE.defaultBlockState(), Blocks.COAL_BLOCK.defaultBlockState(), Blocks.ANDESITE.defaultBlockState(), -8, 80, 0.1F, 0.3F, 14),
    GOLD(Blocks.GOLD_ORE.defaultBlockState(), Blocks.DEEPSLATE_GOLD_ORE.defaultBlockState(), Blocks.RAW_GOLD_BLOCK.defaultBlockState(), Blocks.DIORITE.defaultBlockState(), -60, 30, 0.05F, 0.15F, 6),
    REDSTONE(Blocks.REDSTONE_ORE.defaultBlockState(), Blocks.DEEPSLATE_REDSTONE_ORE.defaultBlockState(), Blocks.REDSTONE_BLOCK.defaultBlockState(), Blocks.SMOOTH_BASALT.defaultBlockState(), -60, 30, 0.1F, 0.2F, 6),
    LAPIS(Blocks.LAPIS_ORE.defaultBlockState(), Blocks.DEEPSLATE_LAPIS_ORE.defaultBlockState(), Blocks.CALCITE.defaultBlockState(), Blocks.CALCITE.defaultBlockState(), -30, 40, 0.1F, 0.15F, 4),
    EMERALD(Blocks.EMERALD_ORE.defaultBlockState(), Blocks.DEEPSLATE_EMERALD_ORE.defaultBlockState(), Blocks.CALCITE.defaultBlockState(), Blocks.CALCITE.defaultBlockState(), -30, 8, 0.01F, 0.03F, 1),
    DIAMOND(Blocks.DIAMOND_ORE.defaultBlockState(), Blocks.DEEPSLATE_DIAMOND_ORE.defaultBlockState(), Blocks.DEEPSLATE_COAL_ORE.defaultBlockState(), Blocks.BLACKSTONE.defaultBlockState(), -60, 8, 0.02F, 0.05F, 2);

    static VeinType[] veinTypes = { VeinType.DIAMOND, VeinType.COAL, VeinType.GOLD, VeinType.REDSTONE, VeinType.IRON, VeinType.LAPIS, VeinType.COPPER, VeinType.EMERALD };

    public final BlockState ore;
    public final BlockState deepslateOre;
    public final BlockState rawOreBlock;
    public final BlockState filler;
    public final int minY;
    public final int maxY;
    public final float richnessMin;
    public final float richnessMax;
    final int weight;

    private VeinType(final BlockState ore, final BlockState deepslateOre, final BlockState rawOreBlock, final BlockState filler, final int minY, final int maxY, final float richnessMin, final float richnessMax, final int weight) {
        this.ore = ore;
        this.deepslateOre = deepslateOre;
        this.rawOreBlock = rawOreBlock;
        this.filler = filler;
        this.minY = minY;
        this.maxY = maxY;
        this.richnessMin = richnessMin;
        this.richnessMax = richnessMax;
        this.weight = weight;
    }

    public boolean canPlace (float y) {
        return y > minY && y < maxY;
    }

    public static ArrayList<VeinType> getWeightedVeinTypes() {
        ArrayList<VeinType> types = new ArrayList<>();
        for (VeinType type : veinTypes) {
            for (int i = 0; i < type.weight; i++) {
                types.add(type);
            }
        }
        return types;
    }
}