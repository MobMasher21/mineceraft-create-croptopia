package com.mobmasher21.create_croptopia.datagen;

import com.mobmasher21.create_croptopia.AllItemTags;
import com.mobmasher21.create_croptopia.CreateCroptopia;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider.TagLookup;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

/**
 * Generates one-way compatibility bridges between Create's canonical ingredient tags
 * and the legacy common tags populated by Croptopia.
 */
public class CreateCroptopiaItemTagProvider extends ItemTagsProvider {

    /**
     * Creates the item-tag compatibility provider.
     *
     * @param output generated-resource destination
     * @param registries registry lookup supplied by datagen
     * @param blockTags completed block-tag lookup required by {@link ItemTagsProvider}
     * @param existingFileHelper validator for referenced external tags
     */
    public CreateCroptopiaItemTagProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> registries,
            CompletableFuture<TagLookup<Block>> blockTags,
            ExistingFileHelper existingFileHelper
    ) {
        super(output, registries, blockTags, CreateCroptopia.ID, existingFileHelper);
    }

    /**
     * Extends each canonical tag with the corresponding Croptopia legacy tag.
     *
     * <p>The bridges are deliberately not reversed, because making both tags include
     * each other would create circular tag references.</p>
     *
     * @param registries available game and mod registries
     */
    @Override
    public void addTags(HolderLookup.Provider registries) {
        tag(AllItemTags.FLOURS)
                .addOptionalTag(AllItemTags.LEGACY_FLOUR.location());

        tag(AllItemTags.DOUGH)
                .addOptionalTag(AllItemTags.LEGACY_DOUGHS.location());

        tag(AllItemTags.OATS)
                .addOptionalTag(AllItemTags.LEGACY_OAT.location());
    }
}
