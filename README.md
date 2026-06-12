# Legendaryz1

A Minecraft **1.20.1** Fabric mod that adds 4 legendary weapons/armor pieces plus a crafting
material and the crafting recipes that tie them together.

## What's included

| Item | Type | Crafted from |
|------|------|--------------|
| `legendary_ingot` | Crafting material | 1× diamond + 1× gold ingot + 1× redstone (shapeless) |
| `legendary_sword` | Weapon | 2× legendary ingot + 1× stick |
| `legendary_axe` | Weapon | 3× legendary ingot + 2× stick |
| `legendary_helmet` | Armor | 5× legendary ingot |
| `legendary_chestplate` | Armor | 8× legendary ingot |

All items appear in their own creative tab ("Legendaryz1").

> The textures under `src/main/resources/assets/legendaryz1/textures/` are **flat-coloured
> placeholders**. Replace them with real 16×16 item art (and 64×32 armor layers) when you're ready.

## Requirements

- A JDK to launch Gradle (any recent one works — this repo was set up with JDK 25).
- Gradle automatically downloads a **JDK 17** toolchain to compile and run the game, because
  Minecraft 1.20.1 runs on Java 17. You don't need to install Java 17 yourself.

## Running

From the project root (`gradlew.bat` on Windows, `./gradlew` on macOS/Linux):

```bash
./gradlew runClient   # launch the game with the mod loaded
./gradlew runServer   # launch a dev server
./gradlew build       # compile + build the mod jar into build/libs/
./gradlew runDatagen  # (optional) run data generators – see below
```

## Project structure

```
src/
  main/java/com/Stone/legendaryz1/
    Legendaryz1.java            # main entry point (common, client + server)
    item/
      ModItems.java             # registers every item  ← add new items here
      ModItemGroups.java        # the creative tab
      ModToolMaterials.java     # stats for weapons/tools
      ModArmorMaterials.java    # stats for armor
  client/java/com/Stone/legendaryz1/client/
    Legendaryz1Client.java      # client-only entry point (renderers, etc.)
    Legendaryz1DataGenerator.java  # optional data generation
  main/resources/
    fabric.mod.json             # mod metadata + entry points
    assets/legendaryz1/
      lang/                     # en_us.json, de_de.json (item names)
      models/item/              # one model per item
      textures/item/            # 16×16 inventory icons
      textures/models/armor/    # 64×32 armor layers (legendary_layer_1/2.png)
    data/legendaryz1/recipes/   # crafting recipes (JSON)
```

## How to add another weapon or armor piece

1. **Register the item** in `ModItems.java`, e.g.:
   ```java
   public static final Item LEGENDARY_LEGGINGS = registerItem("legendary_leggings",
           new ArmorItem(ModArmorMaterials.LEGENDARY, ArmorItem.Type.LEGGINGS, new FabricItemSettings()));
   ```
2. **Add it to the creative tab** in `ModItemGroups.java` (`entries.add(...)`).
3. **Add a translation** in `lang/en_us.json` (and `de_de.json`):
   `"item.legendaryz1.legendary_leggings": "Legendary Leggings"`.
4. **Add a model** `models/item/legendary_leggings.json` (use `minecraft:item/generated` for
   armor/items, `minecraft:item/handheld` for tools/weapons).
5. **Add a 16×16 texture** `textures/item/legendary_leggings.png`.
6. **Add a recipe** in `data/legendaryz1/recipes/legendary_leggings.json`.

That's the whole loop for any new item.

## Data generation (optional)

`Legendaryz1DataGenerator` is wired up but registers no providers yet, because every asset/recipe
is hand-written for clarity. If you later want Minecraft to generate models, recipes or lang files
for you, add providers in that class (`pack.addProvider(...)`) and run `./gradlew runDatagen`.
Generated files land in `src/main/generated/`.
