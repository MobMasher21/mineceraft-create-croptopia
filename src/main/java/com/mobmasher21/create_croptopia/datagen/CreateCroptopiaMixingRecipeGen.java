package com.mobmasher21.create_croptopia.datagen;

import com.mobmasher21.create_croptopia.CreateCroptopia;
import com.simibubi.create.api.data.recipe.MixingRecipeGen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

/**
 * Generates every Mechanical Mixer and heated-basin recipe from the recipe catalog.
 *
 * <p>Recipes that differed only by dairy milk versus soy milk are represented once
 * through {@code create_croptopia:milk}. Repeated ingredients remain repeated so their
 * required counts match the planning table.</p>
 */
public class CreateCroptopiaMixingRecipeGen extends MixingRecipeGen {

    /**
     * Creates and registers the complete mixing recipe catalog.
     *
     * @param output generated-resource destination
     * @param registries registry lookup supplied by datagen
     */
    public CreateCroptopiaMixingRecipeGen(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> registries
    ) {
        super(output, registries, CreateCroptopia.ID);
        registerRecipes();
    }

    /** Registers all table-defined mixing recipes. */
    private void registerRecipes() {
        recipe("apricot_jam", true, "250mB create_croptopia:apricot_jam",
                "minecraft:sugar",
                "#c:apricots");
        recipe("blackberry_jam", true, "250mB create_croptopia:blackberry_jam",
                "minecraft:sugar",
                "#c:blackberries");
        recipe("blueberry_jam", true, "250mB create_croptopia:blueberry_jam",
                "minecraft:sugar",
                "#c:blueberries");
        recipe("cherry_jam", true, "250mB create_croptopia:cherry_jam",
                "minecraft:sugar",
                "#c:cherries");
        recipe("elderberry_jam", true, "250mB create_croptopia:elderberry_jam",
                "minecraft:sugar",
                "#c:elderberries");
        recipe("grape_jam", true, "250mB create_croptopia:grape_jam",
                "minecraft:sugar",
                "#c:grapes");
        recipe("peach_jam", true, "250mB create_croptopia:peach_jam",
                "minecraft:sugar",
                "#c:peaches");
        recipe("raspberry_jam", true, "250mB create_croptopia:raspberry_jam",
                "minecraft:sugar",
                "#c:raspberries");
        recipe("strawberry_jam", true, "250mB create_croptopia:strawberry_jam",
                "minecraft:sugar",
                "#c:strawberries");
        recipe("banana_smoothie", false, "250mB create_croptopia:banana_smoothie",
                "250mB #create_croptopia:milk",
                "minecraft:ice",
                "#c:bananas");
        recipe("strawberry_smoothie", false, "250mB create_croptopia:strawberry_smoothie",
                "250mB #create_croptopia:milk",
                "minecraft:ice",
                "#c:strawberries");
        recipe("mango_ice_cream", false, "croptopia:mango_ice_cream",
                "250mB #create_croptopia:milk",
                "minecraft:ice",
                "#c:mangos",
                "minecraft:sugar",
                "minecraft:egg");
        recipe("pecan_ice_cream", false, "croptopia:pecan_ice_cream",
                "250mB #create_croptopia:milk",
                "minecraft:ice",
                "#c:pecans",
                "minecraft:sugar",
                "minecraft:egg");
        recipe("strawberry_ice_cream", false, "croptopia:strawberry_ice_cream",
                "250mB #create_croptopia:milk",
                "minecraft:ice",
                "#c:strawberries",
                "minecraft:sugar",
                "minecraft:egg");
        recipe("vanilla_ice_cream", false, "croptopia:vanilla_ice_cream",
                "250mB #create_croptopia:milk",
                "minecraft:ice",
                "#c:vanilla",
                "minecraft:sugar",
                "minecraft:egg");
        recipe("cheese", true, "croptopia:cheese",
                "250mB #create_croptopia:milk",
                "#c:salts");
        recipe("butter", false, "croptopia:butter",
                "250mB #create_croptopia:milk",
                "#c:salts");
        recipe("soy_sauce", true, "250mB create_croptopia:soy_sauce",
                "250mB #minecraft:water",
                "#c:soybeans");
        recipe("soy_milk", false, "250mB create_croptopia:soy_milk",
                "250mB #minecraft:water",
                "#c:soybeans");
        recipe("kale_smoothie", false, "250mB create_croptopia:kale_smoothie",
                "250mB #create_croptopia:milk",
                "minecraft:ice",
                "#c:kale",
                "#c:mangos",
                "#c:tomatoes",
                "250mB #create_croptopia:yoghurt");
        recipe("fruit_smoothie", false, "250mB create_croptopia:fruit_smoothie",
                "250mB #create_croptopia:milk",
                "minecraft:ice",
                "#c:fruits",
                "#c:fruits",
                "#c:fruits");
        recipe("chocolate_milkshake", false, "250mB create_croptopia:chocolate_milkshake",
                "250mB #create_croptopia:milk",
                "croptopia:vanilla_ice_cream",
                "#c:chocolates");
        recipe("beer", true, "250mB create_croptopia:beer",
                "250mB #minecraft:water",
                "#c:hops",
                "#c:barley");
        recipe("wine", false, "250mB create_croptopia:wine",
                "250mB #minecraft:water",
                "#c:grapes",
                "#c:grapes");
        recipe("mead", false, "250mB create_croptopia:mead",
                "250mB #minecraft:water",
                "250mB #c:honey");
        recipe("rum", false, "250mB create_croptopia:rum",
                "250mB #minecraft:water",
                "250mB #create_croptopia:molasses");
        recipe("pumpkin_spice_latte", false, "250mB create_croptopia:pumpkin_spice_latte",
                "250mB #create_croptopia:milk",
                "250mB #create_croptopia:coffee",
                "minecraft:sugar",
                "minecraft:pumpkin",
                "#c:paprika");
        recipe("steamed_rice", true, "croptopia:steamed_rice",
                "250mB #minecraft:water",
                "#c:salts",
                "#c:rice");
        recipe("french_fries", true, "croptopia:french_fries",
                "250mB #create_croptopia:olive_oil",
                "#c:salts",
                "minecraft:potato");
        recipe("sweet_potato_fries", true, "croptopia:sweet_potato_fries",
                "250mB #create_croptopia:olive_oil",
                "#c:salts",
                "#c:sweetpotatos");
        recipe("onion_rings", true, "croptopia:onion_rings",
                "250mB #create_croptopia:olive_oil",
                "#c:salts",
                "#c:flours",
                "#c:onions");
        recipe("doughnut", true, "croptopia:doughnut",
                "250mB #create_croptopia:milk",
                "minecraft:sugar",
                "#c:flours",
                "#c:flours");
        recipe("oatmeal", true, "250mB create_croptopia:oatmeal",
                "250mB #create_croptopia:milk",
                "#c:oat");
        recipe("leek_soup", true, "250mB create_croptopia:leek_soup",
                "250mB #create_croptopia:milk",
                "#c:leek",
                "minecraft:potato");
        recipe("yoghurt", false, "250mB create_croptopia:yoghurt",
                "250mB #create_croptopia:milk",
                "#c:strawberries");
        recipe("scrambled_eggs", true, "croptopia:scrambled_eggs",
                "minecraft:egg",
                "#c:cheeses");
        recipe("lemon_chicken", false, "croptopia:lemon_chicken",
                "#croptopia:chicken_replacements",
                "#c:lemons",
                "#c:chile_peppers",
                "#c:tomatoes");
        recipe("fried_chicken", true, "croptopia:fried_chicken",
                "250mB #create_croptopia:olive_oil",
                "#c:flours",
                "#croptopia:chicken_replacements",
                "#c:chile_peppers");
        recipe("chicken_and_noodles", true, "250mB create_croptopia:chicken_and_noodles",
                "250mB #create_croptopia:olive_oil",
                "#c:noodles",
                "#c:chile_peppers",
                "#croptopia:chicken_replacements");
        recipe("chicken_and_dumplings", true, "croptopia:chicken_and_dumplings",
                "250mB #minecraft:water",
                "#c:foods/dough",
                "#c:chile_peppers",
                "minecraft:chicken");
        recipe("tofu_and_dumplings", true, "croptopia:tofu_and_dumplings",
                "250mB #minecraft:water",
                "#c:foods/dough",
                "#c:chile_peppers",
                "#c:tofu");
        recipe("spaghetti_squash", true, "croptopia:spaghetti_squash",
                "250mB #create_croptopia:olive_oil",
                "#c:squashes",
                "#c:chile_peppers");
        recipe("chicken_and_rice", true, "croptopia:chicken_and_rice",
                "250mB #create_croptopia:olive_oil",
                "#c:rice",
                "minecraft:chicken",
                "#c:chile_peppers");
        recipe("egg_roll", false, "croptopia:egg_roll",
                "#c:foods/dough",
                "#c:lettuce",
                "minecraft:egg",
                "#croptopia:meat_replacements");
        recipe("cashew_chicken", false, "croptopia:cashew_chicken",
                "250mB #create_croptopia:soy_sauce",
                "minecraft:cooked_chicken",
                "minecraft:carrot",
                "#c:cabbage",
                "#c:cashews");
        recipe("yam_jam", true, "croptopia:yam_jam",
                "500mB #create_croptopia:milk",
                "#c:yams",
                "#c:vanilla");
        recipe("banana_cream_pie", false, "croptopia:banana_cream_pie",
                "250mB #create_croptopia:milk",
                "#c:bananas",
                "minecraft:egg",
                "minecraft:sugar",
                "#c:vanilla");
        recipe("rum_raisin_ice_cream", false, "croptopia:rum_raisin_ice_cream",
                "250mB #create_croptopia:milk",
                "250mB #create_croptopia:rum",
                "minecraft:egg",
                "#c:raisins",
                "minecraft:sugar",
                "minecraft:ice");
        recipe("cheese_cake", false, "croptopia:cheese_cake",
                "250mB #create_croptopia:milk",
                "#c:foods/dough",
                "minecraft:egg",
                "minecraft:sugar",
                "#c:cherries");
        recipe("brownies", false, "croptopia:brownies",
                "250mB #create_croptopia:milk",
                "minecraft:sugar",
                "minecraft:egg",
                "#c:flours",
                "#c:chocolates");
        recipe("horchata", false, "250mB create_croptopia:horchata",
                "250mB #minecraft:water",
                "#c:rice",
                "minecraft:sugar",
                "#c:limes",
                "#c:almonds");
        recipe("carnitas", true, "croptopia:carnitas",
                "minecraft:porkchop",
                "#c:cabbage",
                "#c:onions",
                "#c:tortillas");
        recipe("churros", false, "3x croptopia:churros",
                "250mB #create_croptopia:milk",
                "minecraft:sugar",
                "#c:flours",
                "#c:cinnamon");
        // Create permits only two fluid inputs. Whipping cream therefore enters in
        // its Croptopia bowl, and the empty bowl is returned as a secondary output.
        create("tres_leche_cake", builder -> ProcessingRecipeTable.configure(
                        builder,
                        false,
                        "2x croptopia:tres_leche_cake",
                        "250mB #create_croptopia:milk",
                        "250mB #create_croptopia:rum",
                        "croptopia:whipping_cream",
                        "minecraft:egg",
                        "minecraft:sugar",
                        "#c:vanilla",
                        "#c:flours")
                .output(Items.BOWL));
        recipe("crema", false, "4x croptopia:crema",
                "250mB #create_croptopia:milk",
                "#c:limes",
                "#c:salts");
        recipe("refried_beans", true, "2x croptopia:refried_beans",
                "#c:blackbeans",
                "#c:blackbeans",
                "#c:chile_peppers",
                "#c:cheeses");
        recipe("whipping_cream", false, "1000mB create_croptopia:whipping_cream",
                "250mB #create_croptopia:milk",
                "minecraft:sugar",
                "#c:vanilla");
        recipe("fish_and_chips", false, "croptopia:fish_and_chips",
                "#c:salts",
                "croptopia:pepper",
                "#c:flours",
                "#croptopia:fishes",
                "minecraft:potato");
        recipe("eton_mess", false, "croptopia:eton_mess",
                "250mB #create_croptopia:whipping_cream",
                "minecraft:egg",
                "minecraft:egg",
                "#c:strawberries",
                "#c:strawberries",
                "minecraft:sugar");
        recipe("beef_wellington", true, "croptopia:beef_wellington",
                "#c:flours",
                "#c:onions",
                "#c:mustard",
                "minecraft:beef",
                "croptopia:pepper",
                "minecraft:egg",
                "minecraft:brown_mushroom");
        recipe("tea", true, "croptopia:tea",
                "250mB #minecraft:water",
                "#c:tea_leaves");
        recipe("figgy_pudding", false, "croptopia:figgy_pudding",
                "250mB #minecraft:water",
                "250mB #create_croptopia:whipping_cream",
                "#c:dates",
                "#c:figs",
                "minecraft:sugar",
                "minecraft:egg");
        recipe("treacle_tart", false, "croptopia:treacle_tart",
                "250mB #c:honey",
                "250mB #create_croptopia:whipping_cream",
                "#c:lemons",
                "minecraft:bread",
                "minecraft:bread",
                "minecraft:bread");
        recipe("shepherds_pie", true, "croptopia:shepherds_pie",
                "#c:salts",
                "croptopia:pepper",
                "#croptopia:beef_mutton",
                "minecraft:potato",
                "#c:tomatoes",
                "#c:garlic",
                "#c:onions",
                "#c:corn");
        recipe("sticky_toffee_pudding", false, "croptopia:sticky_toffee_pudding",
                "250mB #minecraft:water",
                "250mB #create_croptopia:whipping_cream",
                "#c:dates",
                "#c:salts",
                "minecraft:sugar",
                "#c:butters",
                "minecraft:egg",
                "#c:vanilla");
        recipe("trifle", false, "croptopia:trifle",
                "250mB #create_croptopia:milk",
                "250mB #create_croptopia:wine",
                "#c:strawberries",
                "minecraft:bread",
                "#c:butters",
                "minecraft:egg",
                "#c:vanilla");
        recipe("ajvar", true, "croptopia:ajvar",
                "250mB #create_croptopia:olive_oil",
                "#c:chile_peppers",
                "#c:bellpeppers",
                "#c:eggplants",
                "#c:garlic",
                "#c:salts");
        recipe("beef_stew", true, "croptopia:beef_stew",
                "minecraft:carrot",
                "minecraft:carrot",
                "minecraft:beef",
                "#c:flours",
                "minecraft:potato");
        recipe("beef_stir_fry", true, "croptopia:beef_stir_fry",
                "250mB #create_croptopia:olive_oil",
                "250mB #create_croptopia:soy_sauce",
                "minecraft:carrot",
                "#c:garlic",
                "minecraft:beef",
                "#c:broccoli");
        recipe("buttered_green_beans", true, "croptopia:buttered_green_beans",
                "#c:salts",
                "croptopia:pepper",
                "#c:butters",
                "#c:greenbeans",
                "#c:gingers");
        recipe("cheesy_asparagus", false, "croptopia:cheesy_asparagus",
                "250mB #create_croptopia:olive_oil",
                "#c:cheeses",
                "croptopia:pepper",
                "#c:asparagus");
        recipe("chocolate_ice_cream", false, "croptopia:chocolate_ice_cream",
                "250mB #create_croptopia:milk",
                "minecraft:ice",
                "#c:chocolates",
                "minecraft:sugar",
                "minecraft:egg");
        recipe("kiwi_sorbet", false, "croptopia:kiwi_sorbet",
                "250mB #c:honey",
                "#c:kiwis",
                "minecraft:ice");
        recipe("nether_wart_stew", true, "croptopia:nether_wart_stew",
                "#c:flours",
                "minecraft:nether_wart",
                "minecraft:warped_fungus",
                "minecraft:crimson_fungus");
        recipe("potato_soup", true, "croptopia:potato_soup",
                "250mB #minecraft:water",
                "#c:flours",
                "minecraft:potato",
                "#c:greenonions",
                "croptopia:bacon");
        recipe("steamed_broccoli", true, "croptopia:steamed_broccoli",
                "250mB #minecraft:water",
                "#c:broccoli",
                "#c:broccoli");
        recipe("steamed_green_beans", true, "croptopia:steamed_green_beans",
                "250mB #minecraft:water",
                "#c:greenbeans",
                "#c:greenbeans");
        recipe("stir_fry", true, "croptopia:stir_fry",
                "250mB #create_croptopia:olive_oil",
                "#c:garlic",
                "#c:broccoli",
                "#c:greenonions",
                "minecraft:carrot",
                "#c:bellpeppers");
        recipe("roasted_pumpkin_seeds", true, "croptopia:roasted_pumpkin_seeds",
                "minecraft:pumpkin_seeds",
                "#c:salts",
                "croptopia:pepper");
        recipe("roasted_sunflower_seeds", true, "croptopia:roasted_sunflower_seeds",
                "minecraft:sunflower",
                "#c:salts",
                "croptopia:pepper");
        recipe("pumpkin_soup", true, "2x croptopia:pumpkin_soup",
                "#c:onions",
                "#c:garlic",
                "croptopia:pepper",
                "#c:salts",
                "minecraft:pumpkin",
                "minecraft:pumpkin");
        recipe("meringue", false, "2x croptopia:meringue",
                "minecraft:egg",
                "minecraft:egg",
                "minecraft:egg",
                "#c:vanilla",
                "minecraft:sugar",
                "#c:salts");
        recipe("cabbage_roll", false, "2x croptopia:cabbage_roll",
                "#croptopia:beef_replacements",
                "#croptopia:beef_replacements",
                "#c:cabbage",
                "#c:cabbage",
                "#c:cabbage",
                "#c:onions",
                "#c:salts",
                "#c:rice");
        recipe("borscht", true, "2x croptopia:borscht",
                "250mB #minecraft:water",
                "minecraft:carrot",
                "minecraft:potato",
                "minecraft:beetroot",
                "#c:onions",
                "#c:tomatoes",
                "#c:garlic",
                "#c:cabbage");
        recipe("goulash", true, "croptopia:goulash",
                "#croptopia:beef_replacements",
                "#croptopia:beef_replacements",
                "#croptopia:pork_replacements",
                "#croptopia:pork_replacements",
                "#c:cabbage",
                "#c:cabbage",
                "#c:tomatoes",
                "#c:onions");
        recipe("beetroot_salad", false, "croptopia:beetroot_salad",
                "minecraft:beetroot",
                "minecraft:beetroot",
                "minecraft:beetroot",
                "#c:lettuce",
                "#c:cheeses",
                "#c:lemons");
        recipe("candied_kumquats", false, "4x croptopia:candied_kumquats",
                "250mB #c:honey",
                "#c:vanilla",
                "#c:kumquats",
                "#c:kumquats",
                "#c:kumquats");
        recipe("steamed_crab", true, "croptopia:steamed_crab",
                "250mB #minecraft:water",
                "#c:crabs");
        recipe("deep_fried_shrimp", true, "2x croptopia:deep_fried_shrimp",
                "minecraft:bread",
                "minecraft:egg",
                "#c:shrimp",
                "#c:shrimp");
        recipe("fried_calamari", true, "2x croptopia:fried_calamari",
                "250mB #create_croptopia:olive_oil",
                "#c:calamari",
                "#c:lemons",
                "#c:sea_lettuce",
                "#c:flours");
        recipe("crab_legs", true, "2x croptopia:crab_legs",
                "#c:butters",
                "#c:garlic",
                "#c:salts",
                "croptopia:pepper",
                "#c:crabs",
                "#c:crabs");
        recipe("steamed_clams", true, "2x croptopia:steamed_clams",
                "#c:butters",
                "#c:garlic",
                "#c:salts",
                "croptopia:pepper",
                "#c:clams",
                "#c:clams");
        recipe("cinnamon_roll", true, "3x croptopia:cinnamon_roll",
                "250mB #create_croptopia:milk",
                "250mB #create_croptopia:whipping_cream",
                "#c:foods/dough",
                "minecraft:egg",
                "#c:butters",
                "#c:salts",
                "minecraft:sugar",
                "#c:cinnamon");
        // Bottled olive oil occupies an item slot so milk and water can use the two
        // fluid slots. One bottle represents the table's 250 mB and is returned.
        create("dauphine_potatoes", builder -> ProcessingRecipeTable.configure(
                        builder,
                        true,
                        "croptopia:dauphine_potatoes",
                        "250mB #create_croptopia:milk",
                        "250mB #minecraft:water",
                        "croptopia:olive_oil",
                        "#c:flours",
                        "#c:butters")
                .output(Items.GLASS_BOTTLE));
        recipe("macaron", true, "2x croptopia:macaron",
                "minecraft:sugar",
                "minecraft:sugar",
                "minecraft:egg",
                "#c:almonds",
                "#c:almonds");
        recipe("quiche", true, "croptopia:quiche",
                "250mB #create_croptopia:milk",
                "minecraft:egg",
                "#c:spinach",
                "#c:flours",
                "#c:onions");
        recipe("sausage", false, "croptopia:sausage",
                "#c:ground_pork",
                "#c:salts",
                "#c:paprika");
        recipe("sunny_side_eggs", true, "2x croptopia:sunny_side_eggs",
                "minecraft:egg",
                "minecraft:egg");
        recipe("sweet_crepes", true, "croptopia:sweet_crepes",
                "250mB #create_croptopia:milk",
                "250mB #create_croptopia:jams",
                "minecraft:egg",
                "minecraft:sugar",
                "#c:flours");
    }

    /**
     * Registers one table-shaped recipe through the shared token parser.
     *
     * @param name recipe identifier path
     * @param heated whether a heated basin is required
     * @param outputToken item or fluid output
     * @param inputTokens ordered item and fluid inputs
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
