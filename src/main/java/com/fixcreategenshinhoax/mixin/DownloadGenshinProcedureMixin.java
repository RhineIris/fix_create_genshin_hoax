package com.fixcreategenshinhoax.mixin;

import create_genshin_impact.procedures.DownloadGenshinImpactProcedure;
import net.minecraftforge.eventbus.api.Event;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = DownloadGenshinImpactProcedure.class, remap = false)
public abstract class DownloadGenshinProcedureMixin {

    @Inject(method = "execute(Lnet/minecraftforge/eventbus/api/Event;)V",
            at = @At("HEAD"),
            cancellable = true,
            remap = false)
    private static void onExecute(Event event, CallbackInfo ci) {
        ci.cancel();
    }
}
