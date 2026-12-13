package autismclient.modules;

import net.minecraft.client.Minecraft;

public class FullbrightModule extends Module {
    private double oldGamma;

    public FullbrightModule() { super("Fullbright"); }

    @Override
    protected void onEnable(Minecraft mc) {
        oldGamma = mc.options.gamma;
        mc.options.gamma = 16.0;
    }

    @Override
    protected void onDisable(Minecraft mc) {
        mc.options.gamma = oldGamma;
    }
}
