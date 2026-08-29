package com.mobmasher21.create_croptopia;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;

import java.util.List;

/**
 * Central registry and data catalog for every fluid added by Create: Croptopia Factories.
 *
 * <p>Each {@link FluidDefinition} both registers its virtual fluid and supplies the
 * metadata consumed by recipe and texture-atlas data generation. Add new definitions
 * here and include them in {@link #ALL} so every downstream generator can discover them.</p>
 */
public class AllFluids {
    /**
     * Molasses empties from its Croptopia container without returning a bottle.
     * Its dedicated colored textures render unchanged with an opaque white tint.
     */
    public static final FluidDefinition MOLASSES = FluidDefinition.textured(
            "molasses",
            "Molasses",
            ResourceLocation.fromNamespaceAndPath("croptopia", "molasses"),
            Items.GLASS_BOTTLE,
            250,
            false
    );

    /**
     * Apple juice converts to and from a Croptopia apple juice bottle at 250 mB.
     * It uses the shared juice texture with a translucent golden-orange ARGB tint.
     */
    public static final FluidDefinition APPLE_JUICE = FluidDefinition.tinted(
            "apple_juice",
            "Apple Juice",
            ResourceLocation.fromNamespaceAndPath("croptopia", "apple_juice"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "juice",
            0xE5FFB52E
    );

    /**
     * Cranberry juice converts to and from a Croptopia cranberry juice bottle at
     * 250 mB. Its shared juice texture receives a translucent deep-cranberry tint.
     */
    public static final FluidDefinition CRANBERRY_JUICE = FluidDefinition.tinted(
            "cranberry_juice",
            "Cranberry Juice",
            ResourceLocation.fromNamespaceAndPath("croptopia", "cranberry_juice"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "juice",
            0xE5A8003E
    );

    /**
     * Grape juice converts to and from a Croptopia grape juice bottle at 250 mB.
     * It uses the shared juice texture with a translucent dark-purple tint.
     */
    public static final FluidDefinition GRAPE_JUICE = FluidDefinition.tinted(
            "grape_juice",
            "Grape Juice",
            ResourceLocation.fromNamespaceAndPath("croptopia", "grape_juice"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "juice",
            0xE5683274
    );

    /**
     * Melon juice converts to and from a Croptopia melon juice bottle at 250 mB.
     * It uses the shared juice texture with a translucent yellow-green tint.
     */
    public static final FluidDefinition MELON_JUICE = FluidDefinition.tinted(
            "melon_juice",
            "Melon Juice",
            ResourceLocation.fromNamespaceAndPath("croptopia", "melon_juice"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "juice",
            0xE5D4FD67
    );

    /**
     * Orange juice converts to and from a Croptopia orange juice bottle at 250 mB.
     * It uses the shared juice texture with a translucent vivid-orange tint.
     */
    public static final FluidDefinition ORANGE_JUICE = FluidDefinition.tinted(
            "orange_juice",
            "Orange Juice",
            ResourceLocation.fromNamespaceAndPath("croptopia", "orange_juice"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "juice",
            0xE5FF5E00
    );

    /**
     * Pineapple juice converts to and from a Croptopia pineapple juice bottle at
     * 250 mB. Its shared juice texture receives a translucent bright-yellow tint.
     */
    public static final FluidDefinition PINEAPPLE_JUICE = FluidDefinition.tinted(
            "pineapple_juice",
            "Pineapple Juice",
            ResourceLocation.fromNamespaceAndPath("croptopia", "pineapple_juice"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "juice",
            0xE5FFF457
    );

    /**
     * Saguaro juice converts to and from a Croptopia saguaro juice bottle at 250 mB.
     * It uses the shared juice texture with a translucent coral-red tint.
     */
    public static final FluidDefinition SAGUARO_JUICE = FluidDefinition.tinted(
            "saguaro_juice",
            "Saguaro Juice",
            ResourceLocation.fromNamespaceAndPath("croptopia", "saguaro_juice"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "juice",
            0xE5FF5349
    );

    /**
     * Tomato juice converts to and from a Croptopia tomato juice bottle at 250 mB.
     * It uses the shared juice texture with a translucent dark-red tint.
     */
    public static final FluidDefinition TOMATO_JUICE = FluidDefinition.tinted(
            "tomato_juice",
            "Tomato Juice",
            ResourceLocation.fromNamespaceAndPath("croptopia", "tomato_juice"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "juice",
            0xF0B21807
    );

    /**
     * Olive oil empties from a Croptopia bottle without returning a glass bottle.
     * It temporarily uses the shared juice texture with a translucent olive tint.
     */
    public static final FluidDefinition OLIVE_OIL = FluidDefinition.tinted(
            "olive_oil",
            "Olive Oil",
            ResourceLocation.fromNamespaceAndPath("croptopia", "olive_oil"),
            Items.GLASS_BOTTLE,
            250,
            false,
            "juice",
            0xD8D8C52A
    );

    /**
     * Soy sauce empties from a Croptopia bottle without returning a glass bottle.
     * It uses the shared juice texture with a nearly opaque dark-brown tint.
     */
    public static final FluidDefinition SOY_SAUCE = FluidDefinition.tinted(
            "soy_sauce",
            "Soy Sauce",
            ResourceLocation.fromNamespaceAndPath("croptopia", "soy_sauce"),
            Items.GLASS_BOTTLE,
            250,
            false,
            "juice",
            0xF0250D06
    );

    /**
     * Coffee converts to and from a Croptopia coffee bottle at 250 mB.
     * It uses the shared juice texture with a nearly opaque coffee-brown tint.
     */
    public static final FluidDefinition COFFEE = FluidDefinition.tinted(
            "coffee",
            "Coffee",
            ResourceLocation.fromNamespaceAndPath("croptopia", "coffee"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "juice",
            0xF03B1F10
    );

    /**
     * Lemonade converts to and from a Croptopia lemonade bottle at 250 mB.
     * It uses the shared juice texture with a translucent pale-yellow tint.
     */
    public static final FluidDefinition LEMONADE = FluidDefinition.tinted(
            "lemonade",
            "Lemonade",
            ResourceLocation.fromNamespaceAndPath("croptopia", "lemonade"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "juice",
            0xD8FFF36B
    );

    /**
     * Limeade converts to and from a Croptopia limeade bottle at 250 mB.
     * It uses the shared juice texture with a translucent yellow-green tint.
     */
    public static final FluidDefinition LIMEADE = FluidDefinition.tinted(
            "limeade",
            "Limeade",
            ResourceLocation.fromNamespaceAndPath("croptopia", "limeade"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "juice",
            0xD8A8E84A
    );

    /**
     * Soy milk converts to and from a Croptopia soy milk bottle at 250 mB.
     * Its dedicated colored textures render unchanged with an opaque white tint.
     */
    public static final FluidDefinition SOY_MILK = FluidDefinition.textured(
            "soy_milk",
            "Soy Milk",
            ResourceLocation.fromNamespaceAndPath("croptopia", "soy_milk"),
            Items.GLASS_BOTTLE,
            250,
            true
    );

    /**
     * Kale smoothie converts to and from a Croptopia kale smoothie bottle at 250 mB.
     * It uses the shared smoothie texture with a fully opaque leafy-green tint.
     */
    public static final FluidDefinition KALE_SMOOTHIE = FluidDefinition.tinted(
            "kale_smoothie",
            "Kale Smoothie",
            ResourceLocation.fromNamespaceAndPath("croptopia", "kale_smoothie"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "smoothie",
            0xFF467F32
    );

    /**
     * Apricot jam empties from its Croptopia container without returning a bottle.
     * It uses the shared jam texture with a nearly opaque apricot-orange tint.
     */
    public static final FluidDefinition APRICOT_JAM = FluidDefinition.tinted(
            "apricot_jam",
            "Apricot Jam",
            ResourceLocation.fromNamespaceAndPath("croptopia", "apricot_jam"),
            Items.GLASS_BOTTLE,
            250,
            false,
            "jam",
            0xF5F09A3E
    );

    /**
     * Blackberry jam empties from its Croptopia container without returning a bottle.
     * It uses the shared jam texture with a nearly opaque blackberry-purple tint.
     */
    public static final FluidDefinition BLACKBERRY_JAM = FluidDefinition.tinted(
            "blackberry_jam",
            "Blackberry Jam",
            ResourceLocation.fromNamespaceAndPath("croptopia", "blackberry_jam"),
            Items.GLASS_BOTTLE,
            250,
            false,
            "jam",
            0xF53A183F
    );

    /**
     * Blueberry jam empties from its Croptopia container without returning a bottle.
     * It uses the shared jam texture with a nearly opaque blueberry-blue tint.
     */
    public static final FluidDefinition BLUEBERRY_JAM = FluidDefinition.tinted(
            "blueberry_jam",
            "Blueberry Jam",
            ResourceLocation.fromNamespaceAndPath("croptopia", "blueberry_jam"),
            Items.GLASS_BOTTLE,
            250,
            false,
            "jam",
            0xF52E397D
    );

    /**
     * Cherry jam empties from its Croptopia container without returning a bottle.
     * It uses the shared jam texture with a nearly opaque cherry-red tint.
     */
    public static final FluidDefinition CHERRY_JAM = FluidDefinition.tinted(
            "cherry_jam",
            "Cherry Jam",
            ResourceLocation.fromNamespaceAndPath("croptopia", "cherry_jam"),
            Items.GLASS_BOTTLE,
            250,
            false,
            "jam",
            0xF5B51E32
    );

    /**
     * Elderberry jam empties from its Croptopia container without returning a bottle.
     * It uses the shared jam texture with a nearly opaque elderberry-purple tint.
     */
    public static final FluidDefinition ELDERBERRY_JAM = FluidDefinition.tinted(
            "elderberry_jam",
            "Elderberry Jam",
            ResourceLocation.fromNamespaceAndPath("croptopia", "elderberry_jam"),
            Items.GLASS_BOTTLE,
            250,
            false,
            "jam",
            0xF545214F
    );

    /**
     * Grape jam empties from its Croptopia container without returning a bottle.
     * It uses the shared jam texture with a nearly opaque grape-purple tint.
     */
    public static final FluidDefinition GRAPE_JAM = FluidDefinition.tinted(
            "grape_jam",
            "Grape Jam",
            ResourceLocation.fromNamespaceAndPath("croptopia", "grape_jam"),
            Items.GLASS_BOTTLE,
            250,
            false,
            "jam",
            0xF55B286D
    );

    /**
     * Peach jam empties from its Croptopia container without returning a bottle.
     * It uses the shared jam texture with a nearly opaque peach-colored tint.
     */
    public static final FluidDefinition PEACH_JAM = FluidDefinition.tinted(
            "peach_jam",
            "Peach Jam",
            ResourceLocation.fromNamespaceAndPath("croptopia", "peach_jam"),
            Items.GLASS_BOTTLE,
            250,
            false,
            "jam",
            0xF5E9785E
    );

    /**
     * Raspberry jam empties from its Croptopia container without returning a bottle.
     * It uses the shared jam texture with a nearly opaque raspberry-red tint.
     */
    public static final FluidDefinition RASPBERRY_JAM = FluidDefinition.tinted(
            "raspberry_jam",
            "Raspberry Jam",
            ResourceLocation.fromNamespaceAndPath("croptopia", "raspberry_jam"),
            Items.GLASS_BOTTLE,
            250,
            false,
            "jam",
            0xF5C9274C
    );

    /**
     * Strawberry jam empties from its Croptopia container without returning a bottle.
     * It uses the shared jam texture with a nearly opaque strawberry-red tint.
     */
    public static final FluidDefinition STRAWBERRY_JAM = FluidDefinition.tinted(
            "strawberry_jam",
            "Strawberry Jam",
            ResourceLocation.fromNamespaceAndPath("croptopia", "strawberry_jam"),
            Items.GLASS_BOTTLE,
            250,
            false,
            "jam",
            0xF5D93646
    );

    /**
     * Banana smoothie converts to and from a Croptopia banana smoothie bottle at
     * 250 mB. It uses the shared smoothie texture with an opaque banana-yellow tint.
     */
    public static final FluidDefinition BANANA_SMOOTHIE = FluidDefinition.tinted(
            "banana_smoothie",
            "Banana Smoothie",
            ResourceLocation.fromNamespaceAndPath("croptopia", "banana_smoothie"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "smoothie",
            0xFFF2D16B
    );

    /**
     * Strawberry smoothie converts to and from a Croptopia strawberry smoothie bottle
     * at 250 mB. It uses the shared smoothie texture with an opaque strawberry tint.
     */
    public static final FluidDefinition STRAWBERRY_SMOOTHIE = FluidDefinition.tinted(
            "strawberry_smoothie",
            "Strawberry Smoothie",
            ResourceLocation.fromNamespaceAndPath("croptopia", "strawberry_smoothie"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "smoothie",
            0xFFE85C72
    );

    /**
     * Fruit smoothie converts to and from a Croptopia fruit smoothie bottle at 250 mB.
     * It uses the shared smoothie texture with an opaque mixed-fruit pink tint.
     */
    public static final FluidDefinition FRUIT_SMOOTHIE = FluidDefinition.tinted(
            "fruit_smoothie",
            "Fruit Smoothie",
            ResourceLocation.fromNamespaceAndPath("croptopia", "fruit_smoothie"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "smoothie",
            0xFFC65A9E
    );

    /**
     * Chocolate milkshake converts to and from a Croptopia chocolate milkshake bottle
     * at 250 mB. It uses the shared smoothie texture with an opaque chocolate tint.
     */
    public static final FluidDefinition CHOCOLATE_MILKSHAKE = FluidDefinition.tinted(
            "chocolate_milkshake",
            "Chocolate Milkshake",
            ResourceLocation.fromNamespaceAndPath("croptopia", "chocolate_milkshake"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "smoothie",
            0xFF653825
    );

    /**
     * Beer converts to and from a Croptopia beer bottle at 250 mB.
     * It temporarily uses the shared juice texture with a translucent amber tint.
     */
    public static final FluidDefinition BEER = FluidDefinition.tinted(
            "beer",
            "Beer",
            ResourceLocation.fromNamespaceAndPath("croptopia", "beer"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "juice",
            0xD8D99020
    );

    /**
     * Wine converts to and from a Croptopia wine bottle at 250 mB.
     * It uses the shared juice texture with a mostly opaque burgundy tint.
     */
    public static final FluidDefinition WINE = FluidDefinition.tinted(
            "wine",
            "Wine",
            ResourceLocation.fromNamespaceAndPath("croptopia", "wine"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "juice",
            0xE56F173A
    );

    /**
     * Mead converts to and from a Croptopia mead bottle at 250 mB.
     * It uses the shared juice texture with a mostly opaque honey-gold tint.
     */
    public static final FluidDefinition MEAD = FluidDefinition.tinted(
            "mead",
            "Mead",
            ResourceLocation.fromNamespaceAndPath("croptopia", "mead"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "juice",
            0xE5D99A24
    );

    /**
     * Rum converts to and from a Croptopia rum bottle at 250 mB.
     * It uses the shared juice texture with a mostly opaque warm-brown tint.
     */
    public static final FluidDefinition RUM = FluidDefinition.tinted(
            "rum",
            "Rum",
            ResourceLocation.fromNamespaceAndPath("croptopia", "rum"),
            Items.GLASS_BOTTLE,
            250,
            true,
            "juice",
            0xE58C4C20
    );

    /**
     * Pumpkin spice latte empties from its Croptopia container without returning a
     * bottle. Its dedicated colored textures render unchanged with an opaque white tint.
     */
    public static final FluidDefinition PUMPKIN_SPICE_LATTE = FluidDefinition.textured(
            "pumpkin_spice_latte",
            "Pumpkin Spice Latte",
            ResourceLocation.fromNamespaceAndPath("croptopia", "pumpkin_spice_latte"),
            Items.GLASS_BOTTLE,
            250,
            false
    );

    /**
     * Oatmeal converts to and from a Croptopia oatmeal bowl at 250 mB.
     * Its dedicated colored textures render unchanged with an opaque white tint.
     */
    public static final FluidDefinition OATMEAL = FluidDefinition.textured(
            "oatmeal",
            "Oatmeal",
            ResourceLocation.fromNamespaceAndPath("croptopia", "oatmeal"),
            Items.BOWL,
            250,
            true
    );

    /**
     * Leek soup converts to and from a Croptopia leek soup bowl at 250 mB.
     * Its dedicated colored textures render unchanged with an opaque white tint.
     */
    public static final FluidDefinition LEEK_SOUP = FluidDefinition.textured(
            "leek_soup",
            "Leek Soup",
            ResourceLocation.fromNamespaceAndPath("croptopia", "leek_soup"),
            Items.BOWL,
            250,
            true
    );

    /**
     * Yoghurt converts to and from a Croptopia yoghurt bowl at 250 mB.
     * Its dedicated strawberry-speckled textures use an opaque white tint.
     */
    public static final FluidDefinition YOGHURT = FluidDefinition.textured(
            "yoghurt",
            "Yoghurt",
            ResourceLocation.fromNamespaceAndPath("croptopia", "yoghurt"),
            Items.BOWL,
            250,
            true
    );

    /**
     * Chicken and noodles converts to and from its Croptopia bowl at 250 mB.
     * Its dedicated colored textures render unchanged with an opaque white tint.
     */
    public static final FluidDefinition CHICKEN_AND_NOODLES = FluidDefinition.textured(
            "chicken_and_noodles",
            "Chicken and Noodles",
            ResourceLocation.fromNamespaceAndPath("croptopia", "chicken_and_noodles"),
            Items.BOWL,
            250,
            true
    );

    /**
     * Horchata empties from a Croptopia bottle without returning a glass bottle.
     * It temporarily uses the shared juice texture with a translucent cream tint.
     */
    public static final FluidDefinition HORCHATA = FluidDefinition.tinted(
            "horchata",
            "Horchata",
            ResourceLocation.fromNamespaceAndPath("croptopia", "horchata"),
            Items.GLASS_BOTTLE,
            250,
            false,
            "juice",
            0xD8E8D8B4
    );

    /**
     * Whipping cream empties from its Croptopia bowl without returning the bowl.
     * Its dedicated colored textures render unchanged with an opaque white tint.
     */
    public static final FluidDefinition WHIPPING_CREAM = FluidDefinition.textured(
            "whipping_cream",
            "Whipping Cream",
            ResourceLocation.fromNamespaceAndPath("croptopia", "whipping_cream"),
            Items.BOWL,
            250,
            false
    );

    /**
     * Peanut butter empties from its Croptopia container without returning a bottle.
     * It uses the shared smoothie texture with a fully opaque roasted-peanut tint.
     * Additional celery processing recipes are intentionally deferred.
     */
    public static final FluidDefinition PEANUT_BUTTER = FluidDefinition.tinted(
            "peanut_butter",
            "Peanut Butter",
            ResourceLocation.fromNamespaceAndPath("croptopia", "peanut_butter"),
            Items.GLASS_BOTTLE,
            250,
            false,
            "smoothie",
            0xFFAD702F
    );

    /**
     * Ordered collection used by recipe and atlas data generators.
     *
     * <p>A definition that is registered above but omitted here will exist in-game,
     * but its automatic filling, emptying, and atlas data will not be generated.</p>
     */
    public static final List<FluidDefinition> ALL = List.of(
            MOLASSES,
            APPLE_JUICE,
            CRANBERRY_JUICE,
            GRAPE_JUICE,
            MELON_JUICE,
            ORANGE_JUICE,
            PINEAPPLE_JUICE,
            SAGUARO_JUICE,
            TOMATO_JUICE,
            OLIVE_OIL,
            SOY_SAUCE,
            COFFEE,
            LEMONADE,
            LIMEADE,
            SOY_MILK,
            KALE_SMOOTHIE,
            APRICOT_JAM,
            BLACKBERRY_JAM,
            BLUEBERRY_JAM,
            CHERRY_JAM,
            ELDERBERRY_JAM,
            GRAPE_JAM,
            PEACH_JAM,
            RASPBERRY_JAM,
            STRAWBERRY_JAM,
            BANANA_SMOOTHIE,
            STRAWBERRY_SMOOTHIE,
            FRUIT_SMOOTHIE,
            CHOCOLATE_MILKSHAKE,
            BEER,
            WINE,
            MEAD,
            RUM,
            PUMPKIN_SPICE_LATTE,
            OATMEAL,
            LEEK_SOUP,
            YOGHURT,
            CHICKEN_AND_NOODLES,
            HORCHATA,
            WHIPPING_CREAM,
            PEANUT_BUTTER
    );

    /**
     * Forces this class to load during mod construction.
     *
     * <p>Java initializes the static definitions when the class is first loaded; each
     * definition performs its Registrate calls as part of that initialization.</p>
     */
    public static void register() {
        // Intentionally empty: invoking this method triggers static class initialization.
    }

    /** Utility class; fluid definitions are exposed through static fields. */
    private AllFluids() {}
}
