package com.mobmasher21.create_croptopia;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

/**
 * Defines common item tags bridged by Create: Croptopia Factories for recipe compatibility.
 *
 * <p>The canonical tags are extended in one direction with Croptopia's legacy tags.
 * Keeping the bridge one-way prevents circular tag references.</p>
 */
public final class AllItemTags {

    /** Canonical plural flour tag used by Create. */
    public static final TagKey<Item> FLOURS = common("flours");

    /** Legacy singular flour tag populated by Croptopia. */
    public static final TagKey<Item> LEGACY_FLOUR = common("flour");

    /** Canonical food-dough tag used by Create and current NeoForge conventions. */
    public static final TagKey<Item> DOUGH = common("foods/dough");

    /** Legacy plural dough tag populated by Croptopia. */
    public static final TagKey<Item> LEGACY_DOUGHS = common("doughs");

    /** Plural oat tag requested by Croptopia's oatmeal recipe. */
    public static final TagKey<Item> OATS = common("oats");

    /**
     * Croptopia's populated oat tag, which intentionally accepts both harvested oats
     * and oat seeds as cereal ingredients.
     */
    public static final TagKey<Item> LEGACY_OAT = common("oat");

    /**
     * Creates an item tag in the shared {@code c} namespace.
     *
     * @param path path portion of the common tag identifier
     * @return an item tag identified by {@code c:<path>}
     */
    private static TagKey<Item> common(String path) {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", path));
    }

    /** Utility class; item tags are exposed through static fields. */
    private AllItemTags() {}
}
