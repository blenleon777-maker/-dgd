package com.armwatch;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.util.Identifier;

public class ArmWatchClient implements ClientModInitializer {
    private static final Identifier WATCH = Identifier.of("armwatch", "textures/gui/watch.png");
    private static final int SIZE = 64; // GUI units; tweak to resize

    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((ctx, tickCounter) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null || mc.options.hudHidden || mc.currentScreen != null) return;
            if (!mc.options.getPerspective().isFirstPerson()) return;

            int w = ctx.getScaledWindowWidth();
            int h = ctx.getScaledWindowHeight();
            int x = (int) (w * 0.22f) - SIZE / 2; // move left/right
            int y = h - SIZE - 4;                  // move up/down
            ctx.drawTexture(RenderPipelines.GUI_TEXTURED, WATCH, x, y, 0f, 0f, SIZE, SIZE, SIZE, SIZE);
        });
    }
}
