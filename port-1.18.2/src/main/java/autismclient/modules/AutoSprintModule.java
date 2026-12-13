package autismclient.modules;

import net.minecraft.client.Minecraft;

public class AutoSprintModule extends Module {
    public AutoSprintModule() { super("AutoSprint"); }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.player.input.forwardImpulse > 0 && !mc.player.isShiftKeyDown()
            && !mc.player.horizontalCollision && mc.player.getFoodData().getFoodLevel() > 6) {
            mc.player.setSprinting(true);
        }
    }
}
