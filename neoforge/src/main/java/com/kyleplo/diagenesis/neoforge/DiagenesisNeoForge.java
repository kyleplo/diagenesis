package com.kyleplo.diagenesis.neoforge;

import net.neoforged.fml.common.Mod;

import com.kyleplo.diagenesis.Diagenesis;

@Mod(Diagenesis.MOD_ID)
public final class DiagenesisNeoForge {
    public DiagenesisNeoForge() {
        // Run our common setup.
        Diagenesis.init();
    }
}
