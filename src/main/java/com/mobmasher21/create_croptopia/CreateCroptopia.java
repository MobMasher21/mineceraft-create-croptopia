package com.mobmasher21.create_croptopia;

import java.util.concurrent.CompletableFuture;

import com.mobmasher21.create_croptopia.datagen.CreateCroptopiaCompactingRecipeGen;
import com.mobmasher21.create_croptopia.datagen.CreateCroptopiaBlockTagProvider;
import com.mobmasher21.create_croptopia.datagen.CreateCroptopiaCrushingRecipeGen;
import com.mobmasher21.create_croptopia.datagen.CreateCroptopiaEmptyingRecipeGen;
import com.mobmasher21.create_croptopia.datagen.CreateCroptopiaFillingRecipeGen;
import com.mobmasher21.create_croptopia.datagen.CreateCroptopiaFluidTagProvider;
import com.mobmasher21.create_croptopia.datagen.CreateCroptopiaItemTagProvider;
import com.mobmasher21.create_croptopia.datagen.CreateCroptopiaMillingRecipeGen;
import com.mobmasher21.create_croptopia.datagen.CreateCroptopiaMixingRecipeGen;
import com.mobmasher21.create_croptopia.datagen.CreateCroptopiaSpriteSourceProvider;
import com.simibubi.create.foundation.data.CreateRegistrate;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

/**
 * Main NeoForge entry point for Create: Croptopia Factories.
 *
     * <p>The constructor attaches Registrate, loads the fluid catalog, and subscribes the
     * data generators used to produce recipes, tags, language, and atlas resources.</p>
 */
@Mod(CreateCroptopia.ID)
public class CreateCroptopia {
    /** Stable namespace used by registrations and generated resources. */
    public static final String ID = "create_croptopia";
    /** Shared Registrate instance used to register the mod's virtual fluids. */
    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(ID);

    /**
     * Initializes registrations and lifecycle listeners on the supplied mod event bus.
     *
     * @param modBus event bus dedicated to this mod container
     */
    public CreateCroptopia(IEventBus modBus) {
        REGISTRATE.registerEventListeners(modBus);

        AllFluids.register();

        modBus.addListener(this::onGatherData);
    }

    /**
     * Creates a namespaced resource identifier owned by this mod.
     *
     * @param path path portion without the namespace
     * @return {@code create_croptopia:<path>}
     */
    public static ResourceLocation asResource(String path) {
        return ResourceLocation.fromNamespaceAndPath(ID, path);
    }

    /**
     * Registers the data generators. Running gradlew runData writes their output into
     * src/generated/resources.
     *
     * <p>The sprite-source provider is client-only because atlases affect rendering.
     * Processing recipes are server data because they define gameplay behavior.</p>
     *
     * @param event supplies output paths, registries, file validation, and side filters
     */
    private void onGatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> registries = event.getLookupProvider();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();

        generator.addProvider(event.includeClient(), new CreateCroptopiaSpriteSourceProvider(
                output,
                registries,
                existingFileHelper
        ));

        generator.addProvider(event.includeServer(), new CreateCroptopiaFluidTagProvider(
                output,
                registries,
                existingFileHelper
        ));

        CreateCroptopiaBlockTagProvider blockTags = new CreateCroptopiaBlockTagProvider(
                output,
                registries,
                existingFileHelper
        );
        generator.addProvider(event.includeServer(), blockTags);
        generator.addProvider(event.includeServer(), new CreateCroptopiaItemTagProvider(
                output,
                registries,
                blockTags.contentsGetter(),
                existingFileHelper
        ));

        generator.addProvider(event.includeServer(), new CreateCroptopiaCrushingRecipeGen(output, registries));
        generator.addProvider(event.includeServer(), new CreateCroptopiaMillingRecipeGen(output, registries));
        generator.addProvider(event.includeServer(), new CreateCroptopiaMixingRecipeGen(output, registries));
        generator.addProvider(event.includeServer(), new CreateCroptopiaCompactingRecipeGen(output, registries));
        generator.addProvider(event.includeServer(), new CreateCroptopiaFillingRecipeGen(output, registries));
        generator.addProvider(event.includeServer(), new CreateCroptopiaEmptyingRecipeGen(output, registries));
    }
}
