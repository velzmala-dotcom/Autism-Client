package autismclient.modules;

import net.minecraft.client.Minecraft;

public abstract class Module {
    private final String name;
    private boolean enabled;

    protected Module(String name) {
        this.name = name;
    }

    public String name() { return name; }

    public boolean isEnabled() { return enabled; }

    public void toggle() {
        enabled = !enabled;
        Minecraft mc = Minecraft.getInstance();
        if (enabled) onEnable(mc);
        else onDisable(mc);
    }

    protected void onEnable(Minecraft mc) {}

    protected void onDisable(Minecraft mc) {}

    public void onTick(Minecraft mc) {}
}
