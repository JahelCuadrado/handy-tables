package com.einsteinmods.handytables.gametest;

import com.einsteinmods.handytables.gametest.mixin.ContainerScreenAccessor;
import com.einsteinmods.handytables.gametest.mixin.RecipeBookComponentAccessor;
import com.einsteinmods.handytables.gametest.mixin.RecipeBookScreenAccessor;
import java.util.List;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CraftingScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.gui.screens.recipebook.RecipeCollection;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.StackedItemContents;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.display.RecipeDisplayEntry;
import net.minecraft.world.item.crafting.display.SlotDisplayContext;
import net.minecraft.world.level.GameType;
import org.jspecify.annotations.Nullable;

/**
 * The real recipe book on a portable crafting table opened from a stack of 5 tables, with materials
 * for 4 crafters: the book (its own counted contents) offers 4 crafters, one per spare table, and
 * the server places them through the real place-recipe packet, one and then "craft max", never
 * taking the table in use.
 */
public final class RecipeBookSparesClientGameTest implements FabricClientGameTest {
  private static final ResourceKey<Recipe<?>> CRAFTER =
      ResourceKey.create(Registries.RECIPE, Identifier.withDefaultNamespace("crafter"));
  private static final int STATION_SLOT = 0;
  private static final int TABLES = 5;
  private static final int CRAFTERS = TABLES - 1;
  private static final int MORE = 2;
  private static final int IRON_PER_CRAFTER = 5;
  private static final int REDSTONE_PER_CRAFTER = 2;
  private static final int IRON_SLOT = 9;
  private static final int REDSTONE_SLOT = 10;
  private static final int DROPPER_SLOT = 11;
  private static final int FIRST_GRID_SLOT = 1;
  private static final int LAST_GRID_SLOT = 9;
  private static final int SLOT_CENTRE = 8;
  private static final int SETTLE_TICKS = 5;
  private static final int WIDE_WIDTH = 640;
  private static final int WIDE_HEIGHT = 360;

  @Override
  public void runTest(ClientGameTestContext context) {
    try (TestSingleplayerContext world = context.worldBuilder().create()) {
      world.getConnection().waitForChunksRender();
      TestServerContext server = world.getServer();
      server.runOnServer(
          minecraftServer -> {
            ServerPlayer player = minecraftServer.getPlayerList().getPlayers().getFirst();
            player.setGameMode(GameType.SURVIVAL);
            Inventory inventory = player.getInventory();
            inventory.setItem(STATION_SLOT, new ItemStack(Items.CRAFTING_TABLE, TABLES));
            inventory.setItem(
                IRON_SLOT, new ItemStack(Items.IRON_INGOT, IRON_PER_CRAFTER * CRAFTERS));
            inventory.setItem(
                REDSTONE_SLOT, new ItemStack(Items.REDSTONE, REDSTONE_PER_CRAFTER * CRAFTERS));
            inventory.setItem(DROPPER_SLOT, new ItemStack(Items.DROPPER, CRAFTERS));
            player.awardRecipesByKey(List.of(CRAFTER));
          });
      // Wide enough for the book beside the screen (narrow, it covers the slots).
      context.getInput().resizeWindow(WIDE_WIDTH, WIDE_HEIGHT);
      context.waitTicks(SETTLE_TICKS);
      Recipe<?> crafter =
          server.computeOnServer(
              minecraftServer ->
                  minecraftServer.getRecipeManager().byKey(CRAFTER).orElseThrow().value());

      context.getInput().pressKey(options -> options.keyInventory);
      context.waitForScreen(InventoryScreen.class);
      // As in play: the book is already open (the inventory shares its open state), so it counts
      // when the station's screen is built, before the server names the locked slot.
      openBook(context);
      hoverStation(context);
      context.getInput().pressKey(options -> options.keyPickItem);
      context.waitForScreen(CraftingScreen.class);
      context.waitTicks(SETTLE_TICKS);

      int offered =
          context.computeOnClient(mc -> contents(mc).getBiggestCraftableStack(crafter, null));
      boolean shown = context.computeOnClient(mc -> crafterEntry(mc).canCraft(contents(mc)));
      if (offered != CRAFTERS || !shown) {
        throw new AssertionError(
            "the book offers " + offered + " crafters (craftable shown: " + shown + ")");
      }

      place(context, false);
      expect(server, "one crafter placed", TABLES - 1, 1);
      place(context, true);
      expect(server, "craft max places one per spare table", 1, CRAFTERS);
      place(context, true);
      expect(server, "the table in use is never placed", 1, CRAFTERS);

      // The stack changes while the station is open: two more tables and materials for two more.
      server.runOnServer(
          minecraftServer -> {
            Inventory inventory =
                minecraftServer.getPlayerList().getPlayers().getFirst().getInventory();
            inventory.getItem(STATION_SLOT).grow(MORE);
            inventory.setItem(IRON_SLOT, new ItemStack(Items.IRON_INGOT, IRON_PER_CRAFTER * MORE));
            inventory.setItem(
                REDSTONE_SLOT, new ItemStack(Items.REDSTONE, REDSTONE_PER_CRAFTER * MORE));
            inventory.setItem(DROPPER_SLOT, new ItemStack(Items.DROPPER, MORE));
          });
      context.waitTicks(SETTLE_TICKS);
      int offeredAfter =
          context.computeOnClient(mc -> contents(mc).getBiggestCraftableStack(crafter, null));
      if (offeredAfter != CRAFTERS + MORE) {
        throw new AssertionError("after the stack changed the book offers " + offeredAfter);
      }
      place(context, true);
      expect(server, "craft max after the change", 1, CRAFTERS + MORE);

      context.runOnClient(mc -> mc.player.closeContainer());
      context.waitForScreen(null);
    }
  }

  private static void openBook(ClientGameTestContext context) {
    context.runOnClient(
        mc -> {
          RecipeBookComponent<?> book = book(mc);
          if (!book.isVisible()) {
            book.toggleVisibility();
          }
        });
    context.waitTicks(SETTLE_TICKS);
  }

  private static void place(ClientGameTestContext context, boolean craftMax) {
    context.runOnClient(
        mc ->
            mc.gameMode.handlePlaceRecipe(
                mc.player.containerMenu.containerId, crafterEntry(mc).id(), craftMax));
    context.waitTicks(SETTLE_TICKS);
  }

  /** The locked slot and the grid hold these many tables on the server. */
  private static void expect(TestServerContext server, String step, int locked, int inGrid) {
    String problem =
        server.computeOnServer(
            minecraftServer -> {
              ServerPlayer player = minecraftServer.getPlayerList().getPlayers().getFirst();
              ItemStack station = player.getInventory().getItem(STATION_SLOT);
              int grid = 0;
              AbstractContainerMenu menu = player.containerMenu;
              for (int slot = FIRST_GRID_SLOT; slot <= LAST_GRID_SLOT; slot++) {
                ItemStack stack = menu.getSlot(slot).getItem();
                if (stack.is(Items.CRAFTING_TABLE)) {
                  grid += stack.getCount();
                }
              }
              boolean ok =
                  station.is(Items.CRAFTING_TABLE)
                      && station.getCount() == locked
                      && grid == inGrid;
              return ok ? "" : "locked slot " + station + ", tables in the grid " + grid;
            });
    if (!problem.isEmpty()) {
      throw new AssertionError(step + ": " + problem);
    }
  }

  private static RecipeBookComponent<?> book(Minecraft minecraft) {
    return ((RecipeBookScreenAccessor) minecraft.gui.screen()).handytablesTest$recipeBook();
  }

  private static StackedItemContents contents(Minecraft minecraft) {
    return ((RecipeBookComponentAccessor) book(minecraft)).handytablesTest$stackedContents();
  }

  private static RecipeDisplayEntry crafterEntry(Minecraft minecraft) {
    @Nullable RecipeDisplayEntry found = null;
    for (RecipeCollection collection : minecraft.player.getRecipeBook().getCollections()) {
      for (RecipeDisplayEntry entry : collection.getRecipes()) {
        for (ItemStack result : entry.resultItems(SlotDisplayContext.fromLevel(minecraft.level))) {
          if (result.is(Items.CRAFTER)) {
            found = entry;
          }
        }
      }
    }
    if (found == null) {
      throw new AssertionError("the crafter is not in the recipe book");
    }
    return found;
  }

  private static void hoverStation(ClientGameTestContext context) {
    double[] centre =
        context.computeOnClient(
            mc -> {
              AbstractContainerScreen<?> screen = (AbstractContainerScreen<?>) mc.gui.screen();
              ContainerScreenAccessor geometry = (ContainerScreenAccessor) screen;
              double scale =
                  (double) mc.getWindow().getScreenWidth() / mc.getWindow().getGuiScaledWidth();
              for (Slot slot : screen.getMenu().slots) {
                if (slot.container == mc.player.getInventory()
                    && slot.getContainerSlot() == STATION_SLOT) {
                  return new double[] {
                    (geometry.handytablesTest$leftPos() + slot.x + SLOT_CENTRE) * scale,
                    (geometry.handytablesTest$topPos() + slot.y + SLOT_CENTRE) * scale
                  };
                }
              }
              throw new AssertionError("no station slot");
            });
    context.getInput().setCursorPos(centre[0], centre[1]);
    context.waitTick();
  }
}
