package com.mobmasher21.create_croptopia;

import java.util.function.Consumer;

import com.tterrag.registrate.builders.FluidBuilder.FluidTypeFactory;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;

/**
 * A fluid type that multiplies a neutral texture by a per-fluid ARGB color.
 *
 * <p>The same client extension is used for JEI, Create tanks, pipes, and other fluid
 * renderers. Shared textures should be grayscale or nearly white; colored source
 * textures will multiply with the tint and may produce unexpected colors.</p>
 */
public final class TintedFluidType extends FluidType {

    private final ResourceLocation stillTexture;
    private final ResourceLocation flowTexture;
    private final int tintColor;

    /**
     * Produces the factory required by Create Registrate's virtual-fluid builder.
     *
     * @param tintColor render multiplier in {@code 0xAARRGGBB} format
     * @return factory that binds the builder-provided textures to this fluid type
     */
    public static FluidTypeFactory create(int tintColor) {
        return (properties, stillTexture, flowTexture) ->
                new TintedFluidType(properties, stillTexture, flowTexture, tintColor);
    }

    /**
     * Creates the runtime fluid type. Instances are constructed through {@link #create}.
     *
     * @param properties NeoForge physical/display properties
     * @param stillTexture still sprite identifier
     * @param flowTexture flowing sprite identifier
     * @param tintColor render multiplier in {@code 0xAARRGGBB} format
     */
    private TintedFluidType(
            Properties properties,
            ResourceLocation stillTexture,
            ResourceLocation flowTexture,
            int tintColor
    ) {
        super(properties);
        this.stillTexture = stillTexture;
        this.flowTexture = flowTexture;
        this.tintColor = tintColor;
    }

    /**
     * Supplies client-only texture and tint information to NeoForge.
     *
     * <p>Both tint overloads are implemented because renderers may work from either a
     * stored {@link FluidStack} or an in-world {@link FluidState}.</p>
     *
     * @param consumer receives this fluid type's client rendering extension
     */
    @Override
    public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
        consumer.accept(new IClientFluidTypeExtensions() {
            @Override
            public ResourceLocation getStillTexture() {
                return stillTexture;
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return flowTexture;
            }

            @Override
            public int getTintColor(FluidStack stack) {
                return tintColor;
            }

            @Override
            public int getTintColor(
                    FluidState state,
                    BlockAndTintGetter getter,
                    BlockPos pos
            ) {
                return tintColor;
            }
        });
    }
}
