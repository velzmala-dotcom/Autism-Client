package autismclient;

import autismclient.gui.ClickGuiScreen;
import autismclient.modules.Module;
import autismclient.modules.ModuleRegistry;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class AutismClientMod implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        KeyMapping openGui = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.autism.gui", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "category.autism"));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (openGui.consumeClick()) mc.setScreen(new ClickGuiScreen());
            if (mc.player == null || mc.level == null) return;
            for (Module module : ModuleRegistry.all()) {
                if (module.isEnabled()) module.onTick(mc);
            }
        });

        HudRenderCallback.EVENT.register((pose, delta) -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.options.renderDebug) return;
            int y = 4;
            for (Module module : ModuleRegistry.all()) {
                if (!module.isEnabled()) continue;
                mc.font.drawShadow(pose, module.name(), 4, y, 0xFF55FFFF);
                y += 10;
            }
        });
    }
}
