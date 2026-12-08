package com.jahirtrap.backstube.init;

import com.jahirtrap.backstube.api.BackstubeMusicDisc;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.NewDatapackRegistryEvent;

public class ModRegistries {
    public static void init(IEventBus bus) {
        bus.addListener(NewDatapackRegistryEvent.class, event ->
                event.worldRegistry(BackstubeMusicDisc.REGISTRY_KEY, BackstubeMusicDisc.DIRECT_CODEC, BackstubeMusicDisc.DIRECT_CODEC));
    }
}
