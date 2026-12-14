package dev.moonlight.client.module;

public enum ModuleCategory {
    COMBAT("Combat"), MOVEMENT("Movement"), RENDER("Render"), PLAYER("Player"), UTILITY("Utility"), HUD("HUD");
    private final String title;
    ModuleCategory(String title) { this.title = title; }
    public String title() { return title; }
}
