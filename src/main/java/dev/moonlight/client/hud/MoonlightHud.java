package dev.moonlight.client.hud;

import dev.moonlight.client.module.ClientModule;
import dev.moonlight.client.module.ModuleManager;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class MoonlightHud {
    private static final int PURPLE = 0xFFB88CFF, WHITE = 0xFFF5F1FA, MUTED = 0xFFB5AFC1, BG = 0xA6101018;
    private MoonlightHud() {}

    public static void register() {
        HudElementRegistry.addLast(Identifier.of("moonlight", "main_hud"), MoonlightHud::render);
    }

    private static void render(DrawContext context, net.minecraft.client.render.RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options.hudHidden) return;
        int x = 7, y = 7;
        if (enabled("Watermark")) {
            String s = "MOONLIGHT"; int w = client.textRenderer.getWidth(s) + 18;
            context.fill(x, y, x + w, y + 17, BG); context.fill(x, y, x + 2, y + 17, PURPLE);
            context.drawText(client.textRenderer, s, x + 8, y + 5, WHITE, true); y += 22;
        }
        if (enabled("FPS")) {
            String s = "FPS  " + client.getCurrentFps(); int w = client.textRenderer.getWidth(s) + 12;
            context.fill(x, y, x + w, y + 15, BG); context.drawText(client.textRenderer, s, x + 6, y + 4, MUTED, true); y += 19;
        }
        if (enabled("Coordinates")) {
            String s = String.format(java.util.Locale.ROOT, "XYZ  %.1f  %.1f  %.1f", client.player.getX(), client.player.getY(), client.player.getZ());
            int w = client.textRenderer.getWidth(s) + 12; context.fill(x, y, x + w, y + 15, BG);
            context.drawText(client.textRenderer, s, x + 6, y + 4, MUTED, true);
        }
        if (enabled("ArrayList")) {
            List<ClientModule> active = new ArrayList<>(ModuleManager.enabled());
            active.removeIf(m -> m.name().equals("ArrayList") || m.name().equals("Watermark"));
            active.sort(Comparator.comparingInt((ClientModule m) -> client.textRenderer.getWidth(m.name())).reversed());
            int right = context.getScaledWindowWidth() - 7, row = 7;
            for (ClientModule module : active) {
                String s = module.name(); int w = client.textRenderer.getWidth(s) + 12;
                context.fill(right - w, row, right, row + 15, BG); context.fill(right - 2, row, right, row + 15, PURPLE);
                context.drawText(client.textRenderer, s, right - w + 6, row + 4, WHITE, true); row += 17;
            }
        }
        if (enabled("Target HUD") && client.targetedEntity != null) {
            String s = "TARGET  " + client.targetedEntity.getName().getString(); int w = client.textRenderer.getWidth(s) + 18;
            int ty = context.getScaledWindowHeight() - 31;
            context.fill(7, ty, 7 + w, ty + 22, BG); context.fill(7, ty, 9, ty + 22, PURPLE);
            context.drawText(client.textRenderer, s, 15, ty + 7, WHITE, true);
        }
    }

    private static boolean enabled(String name) {
        ClientModule module = ModuleManager.find(name);
        return module != null && module.enabled();
    }
}
