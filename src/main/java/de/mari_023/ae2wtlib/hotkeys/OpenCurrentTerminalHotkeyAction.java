package de.mari_023.ae2wtlib.hotkeys;

import appeng.api.features.HotkeyAction;
import de.mari_023.ae2wtlib.api.terminal.ItemWT;
import de.mari_023.ae2wtlib.wct.CraftingTerminalHandler;
import net.minecraft.world.entity.player.Player;

public class OpenCurrentTerminalHotkeyAction implements HotkeyAction {

    @Override
    public boolean run(Player player) {
        var craftingTerminalHandler = CraftingTerminalHandler.getCraftingTerminalHandler(player);
        var terminal = craftingTerminalHandler.getCraftingTerminal();

        if (terminal.isEmpty()) {
            return false;
        }
        var locator = craftingTerminalHandler.getLocator();

        if (locator == null) {
            return false;
        }

        if (terminal.getItem() instanceof ItemWT wt) {
            return wt.open(player, locator, false);
        }

        return false;
    }
}
