package com.mobmasher21.create_croptopia.datagen;

import com.simibubi.create.content.processing.recipe.HeatCondition;
import com.simibubi.create.content.processing.recipe.StandardProcessingRecipe;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Converts compact, table-like recipe tokens into Create processing-recipe builders.
 *
 * <p>This keeps the large Croptopia recipe catalog readable without losing the use of
 * Create's normal typed datagen API. Item tags begin with {@code #}; fluid quantities
 * use {@code mB}; and counted item outputs use {@code x}, for example
 * {@code 250mB #create_croptopia:milk} or {@code 3x croptopia:churros}.</p>
 */
public final class ProcessingRecipeTable {
    private static final Pattern QUANTITY = Pattern.compile("^(\\d+)(mB|x) (.+)$");

    /**
     * Applies all inputs, the output, and the optional heat requirement to a builder.
     *
     * @param builder Create processing-recipe builder to populate
     * @param heated whether the recipe requires a heated basin
     * @param output one item or fluid output token
     * @param inputs item and fluid input tokens
     * @return the populated builder
     * @param <R> concrete Create processing recipe type
     */
    public static <R extends StandardProcessingRecipe<?>> StandardProcessingRecipe.Builder<R> configure(
            StandardProcessingRecipe.Builder<R> builder,
            boolean heated,
            String output,
            String... inputs
    ) {
        for (String input : inputs) {
            addInput(builder, input);
        }

        addOutput(builder, output);
        if (heated) {
            builder.requiresHeat(HeatCondition.HEATED);
        }
        return builder;
    }

    /** Adds one item, item-tag, fluid, or fluid-tag input token. */
    private static <R extends StandardProcessingRecipe<?>> void addInput(
            StandardProcessingRecipe.Builder<R> builder,
            String token
    ) {
        Matcher quantity = QUANTITY.matcher(token);
        if (quantity.matches() && quantity.group(2).equals("mB")) {
            int amount = Integer.parseInt(quantity.group(1));
            String fluidReference = quantity.group(3);
            if (fluidReference.startsWith("#")) {
                builder.require(
                        FluidTags.create(resource(fluidReference.substring(1))),
                        amount
                );
                return;
            }

            Fluid fluid = requiredFluid(resource(fluidReference));
            if (!(fluid instanceof FlowingFluid flowingFluid)) {
                throw new IllegalArgumentException(
                        "Recipe fluid input is not a flowing fluid: " + fluidReference
                );
            }
            builder.require(flowingFluid, amount);
            return;
        }

        if (token.startsWith("#")) {
            builder.require(ItemTags.create(resource(token.substring(1))));
        } else {
            builder.require(requiredItem(resource(token)));
        }
    }

    /** Adds one item, counted-item, or fluid output token. */
    private static <R extends StandardProcessingRecipe<?>> void addOutput(
            StandardProcessingRecipe.Builder<R> builder,
            String token
    ) {
        Matcher quantity = QUANTITY.matcher(token);
        if (!quantity.matches()) {
            builder.output(resource(token));
            return;
        }

        int amount = Integer.parseInt(quantity.group(1));
        String unit = quantity.group(2);
        ResourceLocation outputID = resource(quantity.group(3));
        if (unit.equals("mB")) {
            builder.output(requiredFluid(outputID), amount);
        } else {
            builder.output(1.0f, outputID, amount);
        }
    }

    /** Resolves and validates an item referenced by a table token. */
    private static Item requiredItem(ResourceLocation id) {
        Item item = BuiltInRegistries.ITEM.get(id);
        if (!BuiltInRegistries.ITEM.getKey(item).equals(id)) {
            throw new IllegalArgumentException("Unknown recipe item: " + id);
        }
        return item;
    }

    /** Resolves and validates a fluid referenced by a table token. */
    private static Fluid requiredFluid(ResourceLocation id) {
        Fluid fluid = BuiltInRegistries.FLUID.get(id);
        if (!BuiltInRegistries.FLUID.getKey(fluid).equals(id)) {
            throw new IllegalArgumentException("Unknown recipe fluid: " + id);
        }
        return fluid;
    }

    /** Parses a complete namespaced identifier. */
    private static ResourceLocation resource(String value) {
        return ResourceLocation.parse(value);
    }

    /** Utility class. */
    private ProcessingRecipeTable() {}
}
