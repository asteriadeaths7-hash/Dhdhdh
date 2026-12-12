package com.immersivefx.mixin.shadow;

import com.immersivefx.render.ShadowRenderer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.WorldRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public abstract class WorldRendererShadowMixin {

    // Vanilla'nın (private) katman çizicisi; imza yarn 1.21.1+build.3 ile doğrulandı.
    @Shadow
    protected abstract void renderLayer(RenderLayer renderLayer, double x, double y, double z,
                                        Matrix4f positionMatrix, Matrix4f projectionMatrix);

    /**
     * Sahne çizildikten sonra, post-process zincirinden önce: güneşin gözünden aynı chunk'ları
     * ikinci bir derinlik tamponuna çizer. Hata olursa gölge geçişi kendini kapatır, oyun çökmez.
     */
    @Inject(method = "render", at = @At("TAIL"))
    private void immersivefx$shadowPass(RenderTickCounter tickCounter, boolean renderBlockOutline,
                                        Camera camera, GameRenderer gameRenderer,
                                        LightmapTextureManager lightmapTextureManager,
                                        Matrix4f positionMatrix, Matrix4f projectionMatrix,
                                        CallbackInfo ci) {
        try {
            if (!ShadowRenderer.begin(camera, tickCounter.getTickDelta(true))) return;

            Matrix4f view = ShadowRenderer.lightView();
            Matrix4f proj = ShadowRenderer.lightProj();
            double x = ShadowRenderer.originX();
            double y = ShadowRenderer.originY();
            double z = ShadowRenderer.originZ();

            this.renderLayer(RenderLayer.getSolid(), x, y, z, view, proj);
            this.renderLayer(RenderLayer.getCutoutMipped(), x, y, z, view, proj);
            this.renderLayer(RenderLayer.getCutout(), x, y, z, view, proj);

            ShadowRenderer.end();
        } catch (Throwable t) {
            ShadowRenderer.fail(t);
        }
    }
              }
