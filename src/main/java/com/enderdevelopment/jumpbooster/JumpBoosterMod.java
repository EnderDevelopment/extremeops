package com.enderdevelopment.jumpbooster;

import net.fabricmc.api.ModInitializer;

public final class JumpBoosterMod implements ModInitializer {
    public static final String MOD_ID = "jumpbooster";

    @Override
    public void onInitialize() {
        JumpRewards.init();
    }
}
