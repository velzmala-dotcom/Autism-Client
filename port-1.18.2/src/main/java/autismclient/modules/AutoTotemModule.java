package autismclient.modules;

import net.minecraft.client.Minecraft;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;

public class AutoTotemModule extends Module {
    private static final int OFFHAND_SWAP_BUTTON = 40;

    public AutoTotemModule() { super("AutoTotem"); }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.screen != null || mc.player.isSpectator()) return;
        if (mc.player.getOffhandItem().getItem() == Items.TOTEM_OF_UNDYING) return;
        for (int i = 0; i < mc.player.getInventory().items.size(); i++) {
            if (mc.player.getInventory().items.get(i).getItem() != Items.TOTEM_OF_UNDYING) continue;
            int menuSlot = i < 9 ? 36 + i : i;
            mc.gameMode.handleInventoryMouseClick(mc.player.inventoryMenu.containerId, menuSlot,
                OFFHAND_SWAP_BUTTON, ClickType.SWAP, mc.player);
            return;
        }
    }
}
