package dev.alinou.chestifier.interfaces;

import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.world.inventory.ContainerInput;

public interface SlotClicker {
    void Chestifier$onMouseClick(SlotWidget slot, int invSlot, int button, ContainerInput slotActionType);
    int  Chestifier$getPlayerInventoryStartIndex();
    int  Chestifier$playerInventoryIndexFromSlotIndex(int slot);
    int  Chestifier$slotIndexfromPlayerInventoryIndex(int slot);
}
