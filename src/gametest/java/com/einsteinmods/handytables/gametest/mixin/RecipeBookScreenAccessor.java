package com.einsteinmods.handytables.gametest.mixin;

import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Test-only: a recipe book screen's book. */
@Mixin(AbstractRecipeBookScreen.class)
public interface RecipeBookScreenAccessor {
  @Accessor("recipeBookComponent")
  RecipeBookComponent<?> handytablesTest$recipeBook();
}
