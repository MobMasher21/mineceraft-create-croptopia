package com.mobmasher21.create_croptopia.datagen;

import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

import com.mobmasher21.create_croptopia.AllFluids;
import com.mobmasher21.create_croptopia.CreateCroptopia;

import net.minecraft.client.renderer.texture.atlas.sources.SingleFile;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.common.data.SpriteSourceProvider;

/**
 * Generates the additions to Minecraft's block atlas required by custom fluid sprites.
 *
 * <p>Fluid PNGs are not stitched merely because they exist under {@code textures/fluid}.
 * This provider writes {@code assets/minecraft/atlases/blocks.json}, allowing Create and
 * NeoForge fluid renderers to locate the still and flowing sprites.</p>
 */
public class CreateCroptopiaSpriteSourceProvider extends SpriteSourceProvider {

    /**
     * Creates the client-resource provider.
     *
     * @param output root selected by the data-generator run
     * @param registries completed registry lookup used by NeoForge data providers
     * @param existingFileHelper validates referenced project and dependency resources
     */
    public CreateCroptopiaSpriteSourceProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> registries,
            ExistingFileHelper existingFileHelper
    ) {
        super(output, registries, CreateCroptopia.ID, existingFileHelper);
    }

    /**
     * Adds every distinct fluid texture referenced by {@link AllFluids#ALL}.
     *
     * <p>A {@link LinkedHashSet} prevents repeated atlas entries when many fluids share
     * one family texture while preserving declaration order for stable generated JSON.</p>
     */
    @Override
    protected void gather() {
        SourceList blocks = atlas(BLOCKS_ATLAS);
        Set<ResourceLocation> textures = new LinkedHashSet<>();

        AllFluids.ALL.forEach(definition -> {
            textures.add(definition.stillTexture());
            textures.add(definition.flowTexture());
        });

        textures.forEach(texture -> blocks.addSource(
                new SingleFile(texture, Optional.empty())
        ));
    }
}
