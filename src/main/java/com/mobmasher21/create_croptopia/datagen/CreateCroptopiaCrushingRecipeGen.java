package com.mobmasher21.create_croptopia.datagen;

import com.mobmasher21.create_croptopia.CreateCroptopia;
import com.simibubi.create.api.data.recipe.CrushingRecipeGen;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;

import java.util.concurrent.CompletableFuture;

/** Generates crop threshing and salt-ore crushing recipes. */
public class CreateCroptopiaCrushingRecipeGen extends CrushingRecipeGen {

    /** Croptopia crop item path followed by its seed item path. */
    private static final String[][] CROP_SEEDS = {
            {"artichoke", "artichoke_seed"}, {"asparagus", "asparagus_seed"},
            {"barley", "barley_seed"}, {"basil", "basil_seed"},
            {"bellpepper", "bellpepper_seed"}, {"blackbean", "blackbean_seed"},
            {"blackberry", "blackberry_seed"}, {"blueberry", "blueberry_seed"},
            {"broccoli", "broccoli_seed"}, {"cabbage", "cabbage_seed"},
            {"cantaloupe", "cantaloupe_seed"}, {"cauliflower", "cauliflower_seed"},
            {"celery", "celery_seed"}, {"coffee_beans", "coffee_seed"},
            {"corn", "corn_seed"}, {"cranberry", "cranberry_seed"},
            {"cucumber", "cucumber_seed"}, {"currant", "currant_seed"},
            {"eggplant", "eggplant_seed"}, {"elderberry", "elderberry_seed"},
            {"garlic", "garlic_seed"}, {"ginger", "ginger_seed"},
            {"grape", "grape_seed"}, {"greenbean", "greenbean_seed"},
            {"greenonion", "greenonion_seed"}, {"honeydew", "honeydew_seed"},
            {"hops", "hops_seed"}, {"kale", "kale_seed"}, {"kiwi", "kiwi_seed"},
            {"leek", "leek_seed"}, {"lettuce", "lettuce_seed"},
            {"mustard", "mustard_seed"}, {"oat", "oat_seed"},
            {"olive", "olive_seed"}, {"onion", "onion_seed"},
            {"peanut", "peanut_seed"}, {"pepper", "pepper_seed"},
            {"pineapple", "pineapple_seed"}, {"radish", "radish_seed"},
            {"raspberry", "raspberry_seed"}, {"rhubarb", "rhubarb_seed"},
            {"rice", "rice_seed"}, {"rutabaga", "rutabaga_seed"},
            {"saguaro", "saguaro_seed"}, {"soybean", "soybean_seed"},
            {"spinach", "spinach_seed"}, {"squash", "squash_seed"},
            {"strawberry", "strawberry_seed"}, {"sweetpotato", "sweetpotato_seed"},
            {"tea_leaves", "tea_seed"}, {"tomatillo", "tomatillo_seed"},
            {"tomato", "tomato_seed"}, {"turmeric", "turmeric_seed"},
            {"turnip", "turnip_seed"}, {"vanilla", "vanilla_seeds"},
            {"yam", "yam_seed"}, {"zucchini", "zucchini_seed"}
    };

    /**
     * Registers every crop-to-seed recipe plus the salt-ore recipe.
     *
     * @param output generated-resource destination
     * @param registries registry lookup supplied by datagen
     */
    public CreateCroptopiaCrushingRecipeGen(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> registries
    ) {
        super(output, registries, CreateCroptopia.ID);

        for (String[] cropSeed : CROP_SEEDS) {
            registerCrop(cropSeed[0], cropSeed[1]);
        }

        Item salt = item("salt");
        create("salt_ore", builder -> builder
                .require(item("salt_ore"))
                .output(salt, 4)
                .output(0.5f, salt, 2)
                .duration(150));
    }

    /** Registers one guaranteed seed plus a 20% chance for a second seed. */
    private void registerCrop(String cropPath, String seedPath) {
        Item seed = item(seedPath);
        create(cropPath + "_seeds", builder -> builder
                .require(ItemTags.create(ResourceLocation.parse("c:crops/" + cropPath)))
                .output(seed)
                .output(0.2f, seed)
                .duration(100));
    }

    /** Resolves a Croptopia item used by the data generator. */
    private static Item item(String path) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("croptopia", path));
    }
}
