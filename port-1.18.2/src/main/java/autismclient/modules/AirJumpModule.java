package autismclient.modules;

import net.minecraft.client.Minecraft;

public class AirJumpModule extends Module {
    private boolean wasDown;

    public AirJumpModule() { super("AirJump"); }

    @Override
    public void onTick(Minecraft mc) {
        boolean down = mc.options.keyJump.isDown();
        if (down && !wasDown && mc.screen == null && !mc.player.isOnGround()) {
            mc.player.jumpFromGround();
        }
        wasDown = down;
    }
}
