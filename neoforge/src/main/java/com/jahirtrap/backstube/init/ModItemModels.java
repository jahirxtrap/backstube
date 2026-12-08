package com.jahirtrap.backstube.init;

import com.jahirtrap.backstube.itemmodel.BackstubeMusicDiscItemModel;
import net.minecraft.client.core.registries.ClientRegistries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;

import static com.jahirtrap.backstube.BackstubeMod.MODID;

@EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
public class ModItemModels {
    @SubscribeEvent
    public static void register(RegisterEvent event) {
        event.register(ClientRegistries.ITEM_MODEL_TYPE, BackstubeMusicDiscItemModel.TYPE_ID, () -> BackstubeMusicDiscItemModel.Unbaked.MAP_CODEC);
    }
}
