package com.mobmasher21.create_croptopia.datagen;

import java.util.concurrent.CompletableFuture;

import com.mobmasher21.create_croptopia.AllFluids;
import com.mobmasher21.create_croptopia.AllFluidTags;
import com.mobmasher21.create_croptopia.CreateCroptopia;
import com.mobmasher21.create_croptopia.FluidDefinition;
import com.simibubi.create.api.data.recipe.FillingRecipeGen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;

/**
 * Generates one Create filling recipe for every registered fluid definition.
 *
 * <p>Each recipe consumes the definition's empty container and configured fluid amount,
 * then produces the corresponding Croptopia filled item. Amounts are expressed in
 * millibuckets, where 1000 mB equals one bucket.</p>
 */
public class CreateCroptopiaFillingRecipeGen extends FillingRecipeGen {

    /**
     * Creates all filling recipes from the shared fluid catalog.
     *
     * @param output root selected by the data-generator run
     * @param registries registry lookup required by Minecraft's recipe provider
     */
    public CreateCroptopiaFillingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateCroptopia.ID);

        AllFluids.ALL.forEach(this::createConversion);
        createAdditionalFoodRecipes();
    }

    /**
     * Generates {@code <name>_filling}: fluid plus empty container becomes filled item.
     *
     * @param definition source of the recipe name, ingredients, amount, and output
     */
    private void createConversion(FluidDefinition definition) {
        create(definition.name() + "_filling", builder -> builder
                .require(
                        definition.fluid().get(),
                        definition.amount()
                )
                .require(definition.emptyContainer())
                .output(definition.filledItem()));
    }

    /**
     * Generates food-processing uses that are intentionally independent of
     * {@link FluidDefinition}'s container-conversion metadata.
     */
    private void createAdditionalFoodRecipes() {
        create("toast_with_jam", builder -> builder
                .require(AllFluidTags.JAMS, 250)
                .require(ItemTags.create(ResourceLocation.parse("c:toasts")))
                .output(ResourceLocation.parse("croptopia:toast_with_jam")));

        create("peanut_butter_with_celery", builder -> builder
                .require(AllFluids.PEANUT_BUTTER.identityTag(), 250)
                .require(ItemTags.create(ResourceLocation.parse("c:celery")))
                .output(ResourceLocation.parse("croptopia:peanut_butter_with_celery")));
    }

}
