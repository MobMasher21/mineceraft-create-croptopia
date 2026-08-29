package com.mobmasher21.create_croptopia;

import com.simibubi.create.content.fluids.VirtualFluid;
import com.tterrag.registrate.util.entry.FluidEntry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;

/**
 * Single source of truth for a registered virtual fluid and its item-conversion rules.
 *
 * <p>A definition owns the fluid's registry/display names, source item, empty container,
 * transfer amount, texture pair, tint, and container-return behavior. Recipe and atlas
 * generators consume these values so the same information is not repeated in multiple
 * classes.</p>
 *
 * <p>The fluid is virtual: Create can store and move it through tanks and pipes, but it
 * does not have a bucket or a placeable liquid block.</p>
 */
public final class FluidDefinition {
    private final String name;
    private final String displayName;
    private final ResourceLocation filledItemID;
    private final ItemLike emptyContainer;
    private final int amount;
    private final boolean returnsContainerOnEmptying;
    private final ResourceLocation stillTexture;
    private final ResourceLocation flowTexture;
    private final int tintColor;
    private final TagKey<Fluid> identityTag;

    private final FluidEntry<VirtualFluid> fluid;

    /**
     * Constructs and immediately registers a fully specified virtual fluid.
     *
     * <p>Callers should use {@link #tinted} or {@link #textured}; keeping this constructor
     * private ensures all definitions follow one of the two supported rendering modes.</p>
     *
     * @param name registry path in the Create: Croptopia Factories namespace
     * @param displayName generated English display name
     * @param filledItemID item produced by filling and consumed by emptying
     * @param emptyContainer item consumed during filling
     * @param amount transfer quantity in millibuckets (mB), where 1000 mB is one bucket
     * @param returnsContainerOnEmptying whether emptying also outputs {@code emptyContainer}
     * @param stillTexture texture used for still surfaces such as a tank
     * @param flowTexture texture used where the renderer requests a flowing appearance
     * @param tintColor client render multiplier in {@code 0xAARRGGBB} format
     */
    private FluidDefinition(
            String name,
            String displayName,
            ResourceLocation filledItemID,
            ItemLike emptyContainer,
            int amount,
            boolean returnsContainerOnEmptying,
            ResourceLocation stillTexture,
            ResourceLocation flowTexture,
            int tintColor
    ) {
        this.name = name;
        this.displayName = displayName;
        this.filledItemID = filledItemID;
        this.emptyContainer = emptyContainer;
        this.amount = amount;
        this.returnsContainerOnEmptying = returnsContainerOnEmptying;
        this.stillTexture = stillTexture;
        this.flowTexture = flowTexture;
        this.tintColor = tintColor;
        this.identityTag = FluidTags.create(CreateCroptopia.asResource(name));
        this.fluid = CreateCroptopia.REGISTRATE
                .virtualFluid(
                        name,
                        stillTexture,
                        flowTexture,
                        TintedFluidType.create(tintColor),
                        VirtualFluid::createSource,
                        VirtualFluid::createFlowing
                )
                .tag(identityTag)
                .lang(displayName)
                .register();
    }

    /**
     * Registers a fluid that shares a neutral texture pair with a family of fluids.
     *
     * <p>For example, all juices can use {@code juice_still.png} and
     * {@code juice_flow.png}, while their individual ARGB colors distinguish them.</p>
     *
     * @param name registry path in the Create: Croptopia Factories namespace
     * @param displayName generated English display name
     * @param filledItemID external filled-food item identifier
     * @param emptyContainer container consumed by the filling recipe
     * @param amount transfer quantity in millibuckets
     * @param returnsContainerOnEmptying whether emptying returns the container
     * @param sharedTextureName base texture name without {@code _still} or {@code _flow}
     * @param tintColor client render multiplier in {@code 0xAARRGGBB} format
     * @return the registered fluid definition
     */
    public static FluidDefinition tinted(
            String name,
            String displayName,
            ResourceLocation filledItemID,
            ItemLike emptyContainer,
            int amount,
            boolean returnsContainerOnEmptying,
            String sharedTextureName,
            int tintColor
    ) {
        return new FluidDefinition(
                name,
                displayName,
                filledItemID,
                emptyContainer,
                amount,
                returnsContainerOnEmptying,
                CreateCroptopia.asResource("fluid/" + sharedTextureName + "_still"),
                CreateCroptopia.asResource("fluid/" + sharedTextureName + "_flow"),
                tintColor
        );
    }

    /**
     * Registers a fluid with dedicated, already-colored textures named after the fluid.
     *
     * <p>A white tint ({@code 0xFFFFFFFF}) leaves the PNG colors unchanged. The expected
     * texture paths are {@code fluid/<name>_still} and {@code fluid/<name>_flow}.</p>
     *
     * @param name registry path and dedicated texture base name
     * @param displayName generated English display name
     * @param filledItemID external filled-food item identifier
     * @param emptyContainer container consumed by the filling recipe
     * @param amount transfer quantity in millibuckets
     * @param returnsContainerOnEmptying whether emptying returns the container
     * @return the registered fluid definition
     */
    public static FluidDefinition textured(
            String name,
            String displayName,
            ResourceLocation filledItemID,
            ItemLike emptyContainer,
            int amount,
            boolean returnsContainerOnEmptying
    ) {
        return new FluidDefinition(
                name,
                displayName,
                filledItemID,
                emptyContainer,
                amount,
                returnsContainerOnEmptying,
                CreateCroptopia.asResource("fluid/" + name + "_still"),
                CreateCroptopia.asResource("fluid/" + name + "_flow"),
                0xFFFFFFFF
        );
    }

    /** @return registry path used for the fluid and generated recipe names */
    public String name() {
        return name;
    }

    /** @return generated English display name */
    public String displayName() {
        return displayName;
    }

    /** @return identifier of the external filled item */
    public ResourceLocation filledItemID() {
        return filledItemID;
    }

    /**
     * Resolves the filled item after Minecraft and dependency registries are available.
     *
     * @return registered item represented by {@link #filledItemID}
     */
    public ItemLike filledItem() {
        return BuiltInRegistries.ITEM.get(filledItemID);
    }

    /** @return empty item container required by filling recipes */
    public ItemLike emptyContainer() {
        return emptyContainer;
    }

    /** @return transfer quantity in millibuckets */
    public int amount() {
        return amount;
    }

    /** @return {@code true} when emptying should output the empty container */
    public boolean returnsContainerOnEmptying() {
        return returnsContainerOnEmptying;
    }

    /** @return Registrate handle for the registered Create virtual fluid */
    public FluidEntry<VirtualFluid> fluid() {
        return fluid;
    }

    /** @return still sprite identifier, excluding {@code textures/} and {@code .png} */
    public ResourceLocation stillTexture() {
        return stillTexture;
    }

    /** @return flowing sprite identifier, excluding {@code textures/} and {@code .png} */
    public ResourceLocation flowTexture() {
        return flowTexture;
    }

    /** @return render multiplier in {@code 0xAARRGGBB} format */
    public int tintColor() {
        return tintColor;
    }

    /**
     * Returns the mod-owned identity tag generated from this definition's registry name.
     *
     * <p>Registrate adds both the source and flowing forms of the virtual fluid to this
     * tag. For example, {@code apple_juice} uses
     * {@code create_croptopia:apple_juice}.</p>
     *
     * @return identity tag containing both registered forms of this fluid
     */
    public TagKey<Fluid> identityTag() {
        return identityTag;
    }
}
