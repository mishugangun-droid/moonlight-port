package dev.moonlight.client.module;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModuleManager {
    private static final List<ClientModule> MODULES = new ArrayList<>();
    private ModuleManager() {}

    public static void initialize() {
        if (!MODULES.isEmpty()) return;
        MODULES.add(new ClientModule("Watermark", "Moonlight brand label", ModuleCategory.HUD, true));
        MODULES.add(new ClientModule("ArrayList", "Show enabled visual modules", ModuleCategory.HUD, true));
        MODULES.add(new ClientModule("FPS", "Display frames per second", ModuleCategory.HUD, true));
        MODULES.add(new ClientModule("Coordinates", "Display player coordinates", ModuleCategory.HUD, false));
        MODULES.add(new ClientModule("Target HUD", "Show the entity currently under the crosshair", ModuleCategory.HUD, false));
    }
    public static List<ClientModule> all() { return Collections.unmodifiableList(MODULES); }
    public static List<ClientModule> in(ModuleCategory category) { return MODULES.stream().filter(m -> m.category() == category).toList(); }
    public static List<ClientModule> enabled() { return MODULES.stream().filter(ClientModule::enabled).toList(); }
    public static ClientModule find(String name) { return MODULES.stream().filter(m -> m.name().equals(name)).findFirst().orElse(null); }
}
