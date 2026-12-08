package com.jahirtrap.backstube;

import com.jahirtrap.backstube.init.ModItemModels;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class BackstubeClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModItemModels.init();
    }
}
