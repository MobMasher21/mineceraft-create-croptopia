# Create: Croptopia Factories

Create: Croptopia Factories is a Minecraft 1.21.1 addon that connects
[Croptopia](https://www.curseforge.com/minecraft/mc-mods/croptopia) food production to
[Create](https://www.curseforge.com/minecraft/mc-mods/create). It turns Croptopia drinks,
sauces, jams, smoothies, and other foods into transportable Create fluids and adds Create
processing recipes for automating Croptopia meals.

## Features

- 41 Croptopia foods represented as Create-compatible fluids.
- Animated fluid textures for juices, jams, smoothies, soups, sauces, and other foods.
- Filling and emptying recipes between Croptopia containers and fluid storage.
- Mechanical Mixing recipes for drinks, ingredients, and prepared foods.
- Basin Compacting recipes for pressed, baked, and assembled foods.
- Crushing recipes that recover Croptopia seeds from crops.
- Milling chile peppers into paprika.
- Filling toast with any jam and celery with peanut butter.
- Shared tags for interchangeable milk, jam, flour, dough, and oat ingredients.

The current generated recipe catalog contains:

| Processing type | Recipes |
| --- | ---: |
| Mixing | 99 |
| Compacting | 62 |
| Crushing | 58 |
| Filling | 43 |
| Emptying | 41 |
| Milling | 1 |
| **Total** | **304** |

## Requirements

- Minecraft 1.21.1
- NeoForge 21.1 or newer
- Create 6.0.9–6.0.x
- Croptopia
- EpheroLib

This is a NeoForge mod and is not intended for Fabric or Forge installations.

## Installation

1. Install NeoForge for Minecraft 1.21.1.
2. Install Create, Croptopia, and EpheroLib.
3. Place the Create: Croptopia Factories JAR in the instance's `mods` folder.
4. Start Minecraft.

Recipe viewers such as JEI are optional but useful for browsing the added processing
recipes.

## Building from source

The project requires Java 21. Clone the repository and run the appropriate Gradle wrapper
command from its root.

On Windows:

```powershell
.\gradlew.bat build
```

On Linux or macOS:

```bash
./gradlew build
```

The built JAR is written to `build/libs`.

Useful development tasks:

```text
runClient    Launch the development client
runServer    Launch the development server
runData      Regenerate recipes, tags, language files, and atlas data
```

Data generation writes its results under `src/generated/resources`. Those recipes, tags,
language files, and atlas definitions are part of the mod: after running `runData`, include
the resulting files in the same commit as the source changes.

## Project structure

- `AllFluids.java` contains the complete fluid catalog.
- `FluidDefinition.java` describes registration and container-conversion metadata.
- `datagen/` contains recipe, tag, and texture-atlas generators.
- `src/main/resources/assets/create_croptopia/textures/fluid/` contains the animated base
  textures.
- `src/generated/resources/` contains generated recipes, tags, language, and atlas data.

## Contributing

Bug reports and pull requests are welcome. When changing recipes, please verify that
`runData` completes successfully and test the affected recipes in a development client.

## License

Create: Croptopia Factories is available under the [MIT License](LICENSE).
