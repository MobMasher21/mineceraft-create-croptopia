package com.mobmasher21.create_croptopia;

import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;

/**
 * Defines fluid tags that combine multiple interchangeable fluids.
 *
 * <p>Individual identity tags are created automatically by
 * {@link FluidDefinition}. This class defines broader groups that recipes can
 * accept as a single fluid ingredient.</p>
 */
public final class AllFluidTags {

    /**
     * Fluids that can satisfy recipes accepting either dairy milk or soy milk.
     */
    public static final TagKey<Fluid> MILK = create("milk");

    /**
     * All jam fluids that can satisfy recipes accepting any flavor of jam.
     */
    public static final TagKey<Fluid> JAMS = create("jams");

    /**
     * Creates a fluid tag in the Create: Croptopia Factories namespace.
     *
     * @param name path portion of the tag identifier
     * @return a tag identified by {@code create_croptopia:<name>}
     */
    private static TagKey<Fluid> create(String name) {
        return FluidTags.create(CreateCroptopia.asResource(name));
    }

    /** Utility class; fluid tags are exposed through static fields. */
    private AllFluidTags() {}
}
