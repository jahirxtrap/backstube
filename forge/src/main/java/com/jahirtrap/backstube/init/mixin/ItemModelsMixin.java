package com.jahirtrap.backstube.init.mixin;

import com.jahirtrap.backstube.itemmodel.BackstubeMusicDiscItemModel;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.ItemModels;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemModels.class)
public abstract class ItemModelsMixin {

    @Inject(method = "bootstrap", at = @At("TAIL"))
    private static void bootstrap(WritableRegistry<MapCodec<? extends ItemModel.Unbaked>> registry, CallbackInfo ci) {
        Registry.register(registry, BackstubeMusicDiscItemModel.TYPE_ID, BackstubeMusicDiscItemModel.Unbaked.MAP_CODEC);
    }
}
