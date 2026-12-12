package com.immersivefx.mixin;

import com.immersivefx.render.FrameContext;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.WorldRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public abstract class WorldRendererMixin {

    /**
     * Sahnenin gerçekten çizildiği matrisleri yakalar. SSAO ve güneş konumu için
     * derinlikten görüş uzayı pozisyonunu geri kurarken bire bir aynı projeksiyon gerekir.
     * (2. adımda gölge haritası geçişi de buradan tetiklenecek.)
     */
    @Inject(method = "render", at = @At("HEAD"))
    private void immersivefx$captureMatrices(RenderTickCounter tickCounter, boolean renderBlockOutline,
                                             Camera camera, GameRenderer gameRenderer,
                                             LightmapTextureManager lightmapTextureManager,
                                             Matrix4f positionMatrix, Matrix4f projectionMatrix,
                                             CallbackInfo ci) {
        FrameContext.capture(positionMatrix, projectionMatrix);
    }
}
