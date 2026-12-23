# Handy Tables

<img src="https://cdn.modrinth.com/data/cached_images/41a9831b8bbd7e048a1623ded10d9efce4a14b96.png" alt="Vanilla Friendly: no new blocks or items, made to feel like vanilla, quality of life first" width="720">

<img src="https://raw.githubusercontent.com/JahelCuadrado/handy-tables/main/docs/media/craft.webp" alt="Middle-click the crafting table in your inventory and craft right there" width="100%">

**Middle-click the crafting table in your inventory and craft right there**

<br>

<img src="https://raw.githubusercontent.com/JahelCuadrado/handy-tables/main/docs/media/every-table.webp" alt="Seven stations, one after another: crafting table, stonecutter, smithing table, loom, cartography table, grindstone and an anvil that wears out as you use it" width="100%">

**Seven stations, one after another: crafting table, stonecutter, smithing table, loom, cartography table, grindstone and an anvil that wears out as you use it**

<br>

Use your crafting table, stonecutter, loom, cartography table, smithing table, grindstone and anvil
straight from your inventory: middle-click the item and it opens, no need to place it.

Always leaving crafting tables behind wherever you go? Tired of placing a table just to craft one
thing and then breaking it again? This is the mod for you.

## Features
- **Seven stations in your pocket:** crafting table, stonecutter, loom, cartography table, smithing
  table, grindstone and anvil. Middle-click one in your inventory and its screen opens, exactly as
  if you had placed it: no more carrying a table around to put down and pick up again.
- **From any screen:** your inventory, a chest, a barrel, a furnace or another station. Jump from
  the crafting table to the stonecutter without closing anything.
- **Creative too:** in creative, where middle click copies items, hold `Ctrl` (`Cmd` on macOS) while
  middle-clicking. It follows your "Pick Block" mouse button if you moved it.
- **Back where you were:** middle-click the station again and you return to the chest (or barrel,
  furnace...) you opened it from, or to your inventory.
- **Your station stays put:** while you use it, a small padlock keeps it in its slot so a stray
  click or key can't move or drop it. Carrying a stack? Only the one in use is locked: the spares
  can be moved, dropped or added to as usual.
- **The recipe book plays along:** it never uses the station in your hand as an ingredient.
- **The anvil wears out as you use it:** each use has the same chance to damage it as a placed one:
  chipped, damaged, then broken.
- **A real grindstone:** it gives you the experience from removing enchantments.
- **Sounds right:** each station plays its placing sound when it opens, for you only. You can turn
  it off in the settings.
- **Works with Shulker Toolkit:** craft with the materials inside your shulker boxes and keep their
  windows open next to every station.
- **Lightweight:** no cost while you play; it only does something when you click.
- **Languages:** English, Español (España), Español (México), Português (Brasil), Português (Portugal),
  Français, Deutsch, Italiano, Nederlands, Polski, Türkçe, Русский, Українська, 简体中文, 繁體中文,
  日本語 and 한국어.

## Servers

Install it on both client and server: the server is the one that opens the stations
(singleplayer works out of the box). On servers without the mod, middle click stays vanilla. Server owners can turn stations off for other players in
`config/handytables-server.json` (the singleplayer/LAN host is never limited):

```json
{
  "schemaVersion": 1,
  "allowCraftingTable": true,
  "allowStonecutter": true,
  "allowLoom": true,
  "allowCartographyTable": true,
  "allowSmithingTable": true,
  "allowGrindstone": true,
  "allowAnvil": true
}
```

## Requirements
Minecraft 26.3 or 26.4 · Fabric Loader 0.19.5+ (0.20.1+ on 26.4) · Fabric API · Java 25. Mod Menu optional (settings screen).

## Development

Requires JDK 25. `./gradlew runClient` · `./gradlew build` (compile, format check, JUnit, GameTests)
· `./gradlew spotlessApply`.

## License

MIT.

---

<a href="https://ko-fi.com/jahelcuadrado"><img src="https://raw.githubusercontent.com/JahelCuadrado/handy-tables/main/docs/media/link-ko-fi.png" alt="Support me on Ko-fi" width="172"></a>
<a href="https://github.com/JahelCuadrado"><img src="https://raw.githubusercontent.com/JahelCuadrado/handy-tables/main/docs/media/link-github.png" alt="GitHub" width="172"></a>
<a href="https://github.com/JahelCuadrado/handy-tables/issues"><img src="https://raw.githubusercontent.com/JahelCuadrado/handy-tables/main/docs/media/link-report-bug.png" alt="Report a bug" width="172"></a>
<a href="https://modrinth.com/user/Einstein"><img src="https://raw.githubusercontent.com/JahelCuadrado/handy-tables/main/docs/media/link-more-mods.png" alt="More mods" width="172"></a>

## More mods by JahelCuadrado

| | |
|:-:|:--|
| <a href="https://modrinth.com/mod/ghast-glide"><img src="https://cdn.modrinth.com/data/vWgmebD2/7a9070ab014571a430a2fabcb903c11bb52b78e5.png" alt="Ghast Glide" width="64"></a> | **[Ghast Glide](https://modrinth.com/mod/ghast-glide)**<br>The Happy Ghast as it always should have been: smooth creative-style flight, even through blocks while you build. |
| <a href="https://modrinth.com/mod/shulker-toolkit"><img src="https://cdn.modrinth.com/data/Ee5CCEtH/b5e8c628a39484c37c658477d9d620ee83be5187.png" alt="Shulker Toolkit" width="64"></a> | **[Shulker Toolkit](https://modrinth.com/mod/shulker-toolkit)**<br>Live out of shulker boxes: see inside them, move items in and out, craft and refill without placing them. |
