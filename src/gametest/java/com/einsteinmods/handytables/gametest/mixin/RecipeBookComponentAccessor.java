package com.einsteinmods.handytables.gametest.mixin;

import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.world.entity.player.StackedItemContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Test-only: what the recipe book counted as available (its own contents, as it shows them). */
@Mixin(RecipeBookComponent.class)
public interface RecipeBookComponentAccessor {
  @Accessor("stackedContents")
  StackedItemContents handytablesTest$stackedContents();
}
