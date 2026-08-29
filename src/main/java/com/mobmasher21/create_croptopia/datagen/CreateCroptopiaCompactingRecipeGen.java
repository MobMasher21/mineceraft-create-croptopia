package com.mobmasher21.create_croptopia.datagen;

import com.mobmasher21.create_croptopia.CreateCroptopia;
import com.simibubi.create.api.data.recipe.CompactingRecipeGen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;

import java.util.concurrent.CompletableFuture;

/**
 * Generates the recipe catalog's basin recipes that use Create's compacting type.
 *
 * <p>Create calls these recipes "compacting" even when the visible machine is a
 * Mechanical Press operating over a basin. Dairy milk and soy milk variants are
 * represented once through {@code create_croptopia:milk}.</p>
 */
public class CreateCroptopiaCompactingRecipeGen extends CompactingRecipeGen {

    /**
     * Creates and registers the complete basin-pressing recipe catalog.
     *
     * @param output generated-resource destination
     * @param registries registry lookup supplied by datagen
     */
    public CreateCroptopiaCompactingRecipeGen(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> registries
    ) {
        super(output, registries, CreateCroptopia.ID);
        registerRecipes();
    }

    private void registerRecipes() {
        recipe("molasses", false, "croptopia:molasses",
                "250mB #create_croptopia:molasses");
        recipe("apple_juice", false, "250mB create_croptopia:apple_juice",
                "#c:apples");
        recipe("cranberry_juice", false, "250mB create_croptopia:cranberry_juice",
                "#c:cranberries");
        recipe("grape_juice", false, "250mB create_croptopia:grape_juice",
                "#c:grapes");
        recipe("melon_juice", false, "250mB create_croptopia:melon_juice",
                "#c:melons");
        recipe("orange_juice", false, "250mB create_croptopia:orange_juice",
                "#c:oranges");
        recipe("pineapple_juice", false, "250mB create_croptopia:pineapple_juice",
                "#c:pineapples");
        recipe("saguaro_juice", false, "250mB create_croptopia:saguaro_juice",
                "#c:saguaros");
        recipe("tomato_juice", false, "250mB create_croptopia:tomato_juice",
                "#c:tomatoes");
        recipe("apple_pie", false, "croptopia:apple_pie",
                "minecraft:sugar",
                "minecraft:egg",
                "#c:flours",
                "#c:foods/dough",
                "#c:apples");
        recipe("cherry_pie", false, "croptopia:cherry_pie",
                "minecraft:sugar",
                "minecraft:egg",
                "#c:flours",
                "#c:foods/dough",
                "#c:cherries");
        recipe("pecan_pie", false, "croptopia:pecan_pie",
                "minecraft:sugar",
                "minecraft:egg",
                "#c:flours",
                "#c:foods/dough",
                "#c:pecans");
        recipe("rhubarb_pie", false, "croptopia:rhubarb_pie",
                "minecraft:sugar",
                "minecraft:egg",
                "#c:flours",
                "#c:foods/dough",
                "#c:rhubarb");
        recipe("olive_oil", false, "250mB create_croptopia:olive_oil",
                "#c:olives",
                "#c:olives");
        recipe("noodle", false, "croptopia:noodle",
                "250mB #minecraft:water",
                "#c:salts",
                "#c:flours");
        recipe("tofu", true, "croptopia:tofu",
                "250mB #minecraft:water",
                "#c:soybeans");
        recipe("chocolate", true, "4x croptopia:chocolate",
                "minecraft:cocoa_beans",
                "#c:butters");
        recipe("tortilla", false, "2x croptopia:tortilla",
                "250mB #minecraft:water",
                "#c:flours");
        recipe("coffee", true, "250mB create_croptopia:coffee",
                "250mB #minecraft:water",
                "#c:coffee_beans");
        recipe("lemonade", false, "250mB create_croptopia:lemonade",
                "250mB #minecraft:water",
                "#c:lemons");
        recipe("limeade", false, "250mB create_croptopia:limeade",
                "250mB #minecraft:water",
                "#c:lemons",
                "#c:limes");
        recipe("kale_chips", true, "croptopia:kale_chips",
                "250mB #create_croptopia:olive_oil",
                "#c:salts",
                "#c:kale");
        recipe("potato_chips", true, "croptopia:potato_chips",
                "250mB #create_croptopia:olive_oil",
                "#c:salts",
                "minecraft:potato");
        recipe("peanut_butter_and_jam", false, "croptopia:peanut_butter_and_jam",
                "250mB #create_croptopia:jams",
                "250mB #create_croptopia:peanut_butter",
                "minecraft:bread");
        recipe("grilled_cheese", true, "croptopia:grilled_cheese",
                "minecraft:bread",
                "#c:cheeses");
        recipe("cheeseburger", false, "croptopia:cheeseburger",
                "minecraft:bread",
                "#c:cheeses",
                "#croptopia:beef_replacements");
        recipe("hamburger", false, "croptopia:hamburger",
                "minecraft:bread",
                "minecraft:beef");
        recipe("tofuburger", false, "croptopia:tofuburger",
                "minecraft:bread",
                "#c:lettuce",
                "#c:onions",
                "#c:tofu");
        recipe("pizza", false, "croptopia:pizza",
                "#c:foods/dough",
                "#c:cheeses",
                "#c:tomatoes");
        recipe("supreme_pizza", false, "croptopia:supreme_pizza",
                "#c:foods/dough",
                "#c:cheeses",
                "#c:tomatoes",
                "#c:olives",
                "#c:bellpeppers",
                "#croptopia:meat_replacements");
        recipe("cheese_pizza", false, "croptopia:cheese_pizza",
                "#c:foods/dough",
                "#c:cheeses",
                "#c:cheeses",
                "#c:tomatoes");
        recipe("pineapple_pepperoni_pizza", false, "croptopia:pineapple_pepperoni_pizza",
                "#c:foods/dough",
                "#c:cheeses",
                "#c:tomatoes",
                "#c:pineapples",
                "#c:pineapples",
                "#c:pepperoni");
        recipe("brownies", true, "croptopia:brownies",
                "250mB #create_croptopia:milk",
                "minecraft:sugar",
                "minecraft:egg",
                "#c:flours",
                "#c:chocolates");
        recipe("raisin_oatmeal_cookie", false, "croptopia:raisin_oatmeal_cookie",
                "250mB #create_croptopia:oatmeal",
                "#c:raisins",
                "minecraft:sugar",
                "#c:flours");
        recipe("fajitas", false, "2x croptopia:fajitas",
                "#croptopia:meat_replacements",
                "#c:bellpeppers",
                "#c:tomatoes",
                "#c:onions",
                "#c:cheeses");
        recipe("tamales", false, "2x croptopia:tamales",
                "minecraft:chicken",
                "#c:onions",
                "croptopia:corn_husk",
                "#c:chile_peppers",
                "#c:flours",
                "#c:salts");
        recipe("stuffed_poblanos", true, "croptopia:stuffed_poblanos",
                "#croptopia:meat_replacements",
                "#c:chile_peppers",
                "#c:blackbeans",
                "#c:corn",
                "#c:cheeses",
                "#c:rice");
        recipe("chili_relleno", true, "croptopia:chili_relleno",
                "250mB #create_croptopia:olive_oil",
                "#c:chile_peppers",
                "minecraft:egg",
                "#c:flours",
                "#c:salts");
        recipe("chimichanga", false, "croptopia:chimichanga",
                "croptopia:burrito",
                "#c:flours");
        recipe("quesadilla", true, "2x croptopia:quesadilla",
                "#c:tortillas",
                "#c:tortillas",
                "#croptopia:chicken_replacements",
                "#c:avocados",
                "#c:cheeses");
        recipe("cornish_pasty", true, "croptopia:cornish_pasty",
                "#c:onions",
                "#c:rutabagas",
                "croptopia:pepper",
                "#c:flours",
                "minecraft:beef",
                "minecraft:potato");
        recipe("scones", false, "2x croptopia:scones",
                "minecraft:egg",
                "#c:vanilla",
                "#c:blueberries",
                "#c:salts",
                "#c:flours",
                "minecraft:sugar");
        recipe("eggplant_parmesan", true, "croptopia:eggplant_parmesan",
                "250mB #create_croptopia:olive_oil",
                "#c:basil",
                "#c:eggplants",
                "minecraft:egg",
                "#c:cheeses",
                "minecraft:bread",
                "croptopia:pepper");
        recipe("fruit_cake", false, "3x croptopia:fruit_cake",
                "#c:fruits",
                "#c:salts",
                "minecraft:sugar",
                "#c:lemons",
                "minecraft:egg",
                "#c:pecans",
                "#c:cinnamon",
                "#c:nutmegs");
        recipe("grilled_eggplant", true, "croptopia:grilled_eggplant",
                "250mB #create_croptopia:olive_oil",
                "#c:paprika",
                "croptopia:pepper",
                "#c:salts",
                "#c:eggplants",
                "#c:garlic");
        recipe("lemon_coconut_bar", false, "2x croptopia:lemon_coconut_bar",
                "minecraft:sugar",
                "#c:lemons",
                "minecraft:egg",
                "#c:butters",
                "#c:coconuts",
                "#c:flours");
        recipe("peanut_butter", false, "500mB create_croptopia:peanut_butter",
                "#c:peanuts",
                "#c:peanuts");
        recipe("ratatouille", true, "2x croptopia:ratatouille",
                "250mB #create_croptopia:olive_oil",
                "#c:tomatoes",
                "#c:squashes",
                "#c:zucchini",
                "#c:eggplants",
                "#c:onions",
                "#c:bellpeppers",
                "#c:basil");
        recipe("rhubarb_crisp", false, "croptopia:rhubarb_crisp",
                "#c:oat",
                "#c:flours",
                "#c:salts",
                "minecraft:sugar",
                "#c:butters",
                "#c:cinnamon",
                "#c:rhubarb");
        recipe("roasted_asparagus", true, "2x croptopia:roasted_asparagus",
                "250mB #create_croptopia:olive_oil",
                "#c:asparagus",
                "#c:garlic",
                "#c:salts",
                "croptopia:pepper");
        recipe("roasted_radishes", true, "2x croptopia:roasted_radishes",
                "250mB #create_croptopia:olive_oil",
                "#c:radishes",
                "#c:garlic",
                "#c:salts",
                "croptopia:pepper");
        recipe("roasted_squash", true, "2x croptopia:roasted_squash",
                "250mB #create_croptopia:olive_oil",
                "#c:squashes",
                "#c:garlic",
                "#c:salts",
                "croptopia:pepper");
        recipe("roasted_turnips", true, "2x croptopia:roasted_turnips",
                "250mB #create_croptopia:olive_oil",
                "#c:turnips",
                "#c:garlic",
                "#c:salts",
                "croptopia:pepper");
        recipe("stuffed_artichoke", true, "croptopia:stuffed_artichoke",
                "250mB #create_croptopia:olive_oil",
                "minecraft:bread",
                "#c:cheeses",
                "croptopia:pepper",
                "#c:salts",
                "#c:lemons",
                "#c:artichokes");
        recipe("pumpkin_bars", false, "3x croptopia:pumpkin_bars",
                "#c:vanilla",
                "minecraft:pumpkin",
                "#c:cinnamon",
                "#c:butters",
                "#c:flours",
                "minecraft:sugar",
                "#c:salts",
                "minecraft:egg");
        recipe("tuna_roll", false, "2x croptopia:tuna_roll",
                "minecraft:dried_kelp",
                "#c:rice",
                "#c:onions",
                "#c:tuna");
        recipe("grilled_oysters", true, "2x croptopia:grilled_oysters",
                "#c:cheeses",
                "#c:garlic",
                "#c:lemons",
                "#c:salts",
                "#c:oysters",
                "#c:oysters");
        recipe("anchovy_pizza", false, "croptopia:anchovy_pizza",
                "#c:tomatoes",
                "#c:cheeses",
                "#c:foods/dough",
                "#c:anchovies");
        recipe("mashed_potatoes", true, "croptopia:mashed_potatoes",
                "250mB #create_croptopia:milk",
                "#c:salts",
                "#c:potatoes");
        recipe("baked_crepes", true, "croptopia:baked_crepes",
                "250mB #create_croptopia:milk",
                "#c:spinach",
                "#c:cheeses",
                "minecraft:egg",
                "minecraft:egg",
                "#c:flours");
        recipe("croque_madame", true, "croptopia:croque_madame",
                "minecraft:egg",
                "minecraft:bread",
                "#c:flours",
                "#croptopia:pork_replacements",
                "#c:cheeses",
                "#c:butters");
        recipe("croque_monsieur", true, "croptopia:croque_monsieur",
                "minecraft:bread",
                "#c:flours",
                "#croptopia:pork_replacements",
                "#c:cheeses",
                "#c:butters");
    }

    /**
     * Converts one compact table row into a Create compacting recipe.
     */
    private void recipe(
            String name,
            boolean heated,
            String outputToken,
            String... inputTokens
    ) {
        create(name, builder -> ProcessingRecipeTable.configure(
                builder,
                heated,
                outputToken,
                inputTokens
        ));
    }
}

