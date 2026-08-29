package com.mobmasher21.create_croptopia.datagen;

import java.util.concurrent.CompletableFuture;

import com.mobmasher21.create_croptopia.AllFluids;
import com.mobmasher21.create_croptopia.CreateCroptopia;
import com.mobmasher21.create_croptopia.FluidDefinition;
import com.simibubi.create.api.data.recipe.EmptyingRecipeGen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;

/**
 * Generates one Create emptying recipe for every registered fluid definition.
 *
 * <p>Each recipe consumes the Croptopia filled item and outputs the configured amount
 * of virtual fluid. The definition decides whether the empty container is also returned.</p>
 */
public class CreateCroptopiaEmptyingRecipeGen extends EmptyingRecipeGen {

    /**
     * Creates all emptying recipes from the shared fluid catalog.
     *
     * @param output root selected by the data-generator run
     * @param registries registry lookup required by Minecraft's recipe provider
     */
    public CreateCroptopiaEmptyingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateCroptopia.ID);

        AllFluids.ALL.forEach(this::createConversion);
    }

    /**
     * Generates {@code <name>_emptying}: filled item becomes fluid and, optionally,
     * its reusable empty container.
     *
     * @param definition source of the recipe name, input, outputs, and return behavior
     */
    private void createConversion(FluidDefinition definition) {
        create(definition.name() + "_emptying", builder -> {
            builder
                    .require(definition.filledItem())
                    .output(
                            definition.fluid().get(),
                            definition.amount()
                    );
            if (definition.returnsContainerOnEmptying()) {
                builder.output(definition.emptyContainer());
            }

            return builder;
        });
    }
}
