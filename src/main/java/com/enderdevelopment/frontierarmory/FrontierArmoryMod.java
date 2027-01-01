package com.enderdevelopment.frontierarmory;

import net.fabricmc.api.ModInitializer;

public class FrontierArmoryMod implements ModInitializer {
    public static final String MOD_ID = "frontier_armory";

    @Override
    public void onInitialize() {
        ModItems.init();
        ModCommands.init();
        ModEvents.init();
    }
}
