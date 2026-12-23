/*
 * Copyright (c) 2026. XzeelArcadia & Lumistra Labs. All Rights Reserved.
 * Copyright (c) 2026. Liminalia. GPL 3.0 Licensed.
 * Inspired by Traveler's Titles by YUNG-GANG.
 */

package id.xzeelarcadia.liminalia.effect;

import id.xzeelarcadia.liminalia.compat.CompatHudElement;
import id.xzeelarcadia.liminalia.title.Flash;
import id.xzeelarcadia.liminalia.title.Title;
import id.xzeelarcadia.liminalia.title.TitleManager;
import id.xzeelarcadia.liminalia.util.ColorUtil;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class ImpactFlashRenderer extends CompatHudElement {
    private final TitleManager titles;

    public ImpactFlashRenderer(TitleManager titles) {
        this.titles = titles;
    }

    @Override
    protected void draw(GuiGraphicsExtractor graphics, float partialTick) {
        Title title = titles.current();
        Flash flash = title == null ? null : title.effects().flash();
        if (flash == null) {
            return;
        }
        float alpha = flash.alphaAt(titles.age() + partialTick);
        if (Math.round(alpha * 255.0F) <= 0) {
            return;
        }
        graphics.fill(0, 0, graphics.guiWidth(), graphics.guiHeight(), ColorUtil.withAlpha(flash.rgb(), alpha));
    }
}