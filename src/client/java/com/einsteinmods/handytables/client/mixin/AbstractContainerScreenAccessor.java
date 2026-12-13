package com.einsteinmods.handytables.client.mixin;

import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/**
 * Vanilla {@code AbstractContainerScreen}'s slot widgets: the one under the mouse ({@code
 * #getHoveredSlot}) and their rebuild from the menu's current slots ({@code #updateSlotWidgets}).
 */
@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenAccessor {
  @Invoker("getHoveredSlot")
  @Nullable SlotWidget handytables$hoveredSlot();

  @Invoker("updateSlotWidgets")
  void handytables$updateSlotWidgets();
}
