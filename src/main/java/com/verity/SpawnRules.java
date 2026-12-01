package com.verity;

public final class SpawnRules {
    public static boolean canStalkAtLightLevel(int blockLight) {
        return blockLight <= 7;
    }
}
