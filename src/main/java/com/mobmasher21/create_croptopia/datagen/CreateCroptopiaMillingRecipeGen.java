package com.mobmasher21.create_croptopia.datagen;

import com.mobmasher21.create_croptopia.CreateCroptopia;
import com.simibubi.create.api.data.recipe.MillingRecipeGen;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;

import java.util.concurrent.CompletableFuture;

/** Generates the catalog's Mechanical Mill recipes. */
public class CreateCroptopiaMillingRecipeGen extends MillingRecipeGen {

    /**
     * Registers chile peppers ground into paprika.
     *
     * @param output generated-resource destination
     * @param registries registry lookup supplied by datagen
     */
    public CreateCroptopiaMillingRecipeGen(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> registries
    ) {
        super(output, registries, CreateCroptopia.ID);

        create("paprika", builder -> builder
                .require(ItemTags.create(ResourceLocation.parse("c:chile_peppers")))
                .output(BuiltInRegistries.ITEM.get(ResourceLocation.parse("croptopia:paprika")))
                .duration(100));
    }
}
