/*
 * Copyright (c) 2026. XzeelArcadia & Lumistra Labs. All Rights Reserved.
 * Copyright (c) 2026. Liminalia. GPL 3.0 Licensed.
 * Inspired by Traveler's Titles by YUNG-GANG.
 */

package id.xzeelarcadia.liminalia.compat;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jspecify.annotations.NullMarked;

public abstract class CompatHudElement implements HudElement {
    protected abstract void draw(GuiGraphicsExtractor graphics, float partialTick);

    @NullMarked
    @Override
    public final void extractRenderState(GuiGraphicsExtractor graphics) {
        float partialTick = Minecraft.getInstance().isPaused() ? 0.0F : graphics.partialTicks();
        draw(graphics, partialTick);
    }
}
