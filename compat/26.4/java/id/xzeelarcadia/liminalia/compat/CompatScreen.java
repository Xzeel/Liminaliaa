/*
 * Copyright (c) 2026. XzeelArcadia & Lumistra Labs. All Rights Reserved.
 * Copyright (c) 2026. Liminalia. GPL 3.0 Licensed.
 * Inspired by Traveler's Titles by YUNG-GANG.
 */

package id.xzeelarcadia.liminalia.compat;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.NullMarked;

public abstract class CompatScreen extends Screen {
    protected CompatScreen(Component title) {
        super(title);
    }

    protected abstract void paint(GuiGraphicsExtractor graphics, int mouseX, int mouseY);

    @NullMarked
    @Override
    public final void extractRenderState(GuiGraphicsExtractor graphics) {
        paint(graphics, graphics.mouseX(), graphics.mouseY());
        super.extractRenderState(graphics);
    }
}
