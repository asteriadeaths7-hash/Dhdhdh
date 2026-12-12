package com.immersivefx.mixin;

import com.immersivefx.render.ImmersiveFXRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {

    /**
     * Dünya çizildi, el (hand) henüz çizilmedi: derinlik tamponu hâlâ sahnenin derinliğini
     * taşıyor (vanilla, eli çizmeden hemen önce depth'i temizler). Post-process zinciri tam burada çalışır.
     */
    @Inject(
            method = "renderWorld",
            at = @At(value = "INVOKE_STRING",
                    target = "Lnet/minecraft/util/profiler/Profiler;swap(Ljava/lang/String;)V",
                    args = "ldc=hand")
    )
    private void immersivefx$beforeHand(RenderTickCounter tickCounter, CallbackInfo ci) {
        ImmersiveFXRenderer.render(tickCounter.getTickDelta(true));
    }
  }
