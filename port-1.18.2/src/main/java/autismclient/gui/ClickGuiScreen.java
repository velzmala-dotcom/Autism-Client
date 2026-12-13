package autismclient.gui;

import autismclient.modules.Module;
import autismclient.modules.ModuleRegistry;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.TextComponent;

public class ClickGuiScreen extends Screen {
    private static final int X = 20, Y = 20, WIDTH = 120, ROW = 18;

    public ClickGuiScreen() { super(new TextComponent("AUTISM Client")); }

    @Override
    public void render(PoseStack pose, int mouseX, int mouseY, float delta) {
        fill(pose, X, Y, X + WIDTH, Y + ROW, 0xFF202028);
        font.drawShadow(pose, "AUTISM Client", X + 6, Y + 5, 0xFFFFFFFF);
        int y = Y + ROW;
        for (Module module : ModuleRegistry.all()) {
            fill(pose, X, y, X + WIDTH, y + ROW, module.isEnabled() ? 0xE0007A8A : 0xC0101014);
            font.drawShadow(pose, module.name(), X + 6, y + 5, 0xFFFFFFFF);
            y += ROW;
        }
        super.render(pose, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && mouseX >= X && mouseX < X + WIDTH && mouseY >= Y + ROW) {
            int index = (int) ((mouseY - Y - ROW) / ROW);
            if (index < ModuleRegistry.all().size()) {
                ModuleRegistry.all().get(index).toggle();
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
