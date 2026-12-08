package com.jahirtrap.backstube.init;

import com.jahirtrap.backstube.itemmodel.BackstubeMusicDiscItemModel;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;

public class ModItemModels {
    public static void init() {
        Registry.register(BuiltInClientRegistries.ITEM_MODEL_TYPE, BackstubeMusicDiscItemModel.TYPE_ID, BackstubeMusicDiscItemModel.Unbaked.MAP_CODEC);
    }
}
