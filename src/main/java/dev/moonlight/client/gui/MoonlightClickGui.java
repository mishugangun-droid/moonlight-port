package dev.moonlight.client.gui;

import dev.moonlight.client.ClientConfig;
import dev.moonlight.client.module.ClientModule;
import dev.moonlight.client.module.ModuleCategory;
import dev.moonlight.client.module.ModuleManager;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class MoonlightClickGui extends Screen {
    private static final int PANEL = 0xF20D0D13;
    private static final int PANEL_ALT = 0xFF171720;
    private static final int ACCENT = 0xFF9A67E8;
    private static final int TEXT = 0xFFF2F0F7;
    private static final int MUTED = 0xFF9995A5;
    private ModuleCategory selected = ModuleCategory.HUD;

    public MoonlightClickGui() { super(Text.literal("Moonlight Client")); }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0x9905000B);
        int pw = Math.min(430, width - 24), ph = Math.min(280, height - 24);
        int left = (width - pw) / 2, top = (height - ph) / 2;
        context.fill(left, top, left + pw, top + ph, PANEL);
        context.fill(left, top, left + 3, top + ph, ACCENT);
        context.fill(left + 3, top + 39, left + pw, top + 40, 0xFF302A3A);
        context.drawText(textRenderer, "MOONLIGHT", left + 16, top + 13, TEXT, false);
        context.drawText(textRenderer, "CLIENT  /  1.21.11", left + pw - 116, top + 14, MUTED, false);

        int sx = left + 12, sy = top + 52;
        for (ModuleCategory category : ModuleCategory.values()) {
            boolean active = selected == category;
            int cy = sy + category.ordinal() * 29;
            context.fill(sx, cy, sx + 112, cy + 23, active ? 0xFF30253E : PANEL_ALT);
            if (active) context.fill(sx, cy, sx + 2, cy + 23, ACCENT);
            context.drawText(textRenderer, category.title(), sx + 9, cy + 8, active ? TEXT : MUTED, false);
        }

        int cx = left + 139, cy = top + 54;
        context.drawText(textRenderer, selected.title().toUpperCase(), cx, cy, ACCENT, false);
        context.drawText(textRenderer, "Tap a module row to toggle", cx, cy + 15, MUTED, false);
        int rowY = cy + 35;
        var categoryModules = ModuleManager.in(selected);
        if (categoryModules.isEmpty()) {
            context.drawText(textRenderer, "This category is not migrated yet.", cx, rowY + 6, MUTED, false);
        }
        for (ClientModule module : categoryModules) {
            if (rowY + 28 > top + ph - 12) break;
            context.fill(cx, rowY, left + pw - 14, rowY + 25, PANEL_ALT);
            context.drawText(textRenderer, module.name(), cx + 9, rowY + 5, TEXT, false);
            context.drawText(textRenderer, module.enabled() ? "ON" : "OFF", left + pw - 48, rowY + 5,
                    module.enabled() ? ACCENT : MUTED, false);
            rowY += 31;
        }
        context.drawText(textRenderer, "RIGHT SHIFT  ·  CLOSE", left + 14, top + ph - 15, MUTED, false);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mx = click.x(), my = click.y();
        int pw = Math.min(430, width - 24), ph = Math.min(280, height - 24);
        int left = (width - pw) / 2, top = (height - ph) / 2;
        if (click.button() == 0) {
            int sx = left + 12, sy = top + 52;
            for (ModuleCategory category : ModuleCategory.values()) {
                int cy = sy + category.ordinal() * 29;
                if (inside(mx, my, sx, cy, sx + 112, cy + 23)) { selected = category; return true; }
            }
            int cx = left + 139, rowY = top + 54 + 35;
            for (ClientModule module : ModuleManager.in(selected)) {
                if (inside(mx, my, cx, rowY, left + pw - 14, rowY + 25)) {
                    module.toggle(); ClientConfig.save(); return true;
                }
                rowY += 31;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    private static boolean inside(double x, double y, int l, int t, int r, int b) { return x >= l && x <= r && y >= t && y <= b; }
    @Override public boolean shouldPause() { return false; }
}
