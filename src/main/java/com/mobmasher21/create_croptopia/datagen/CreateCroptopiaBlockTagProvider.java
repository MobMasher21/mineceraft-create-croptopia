package com.mobmasher21.create_croptopia.datagen;

import com.mobmasher21.create_croptopia.CreateCroptopia;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

/**
 * Supplies the block-tag lookup required by Minecraft's item-tag provider.
 *
 * <p>Create: Croptopia Factories does not currently add block tags, so this provider deliberately
 * emits none. Keeping it as a provider allows item tags to copy block tags in the future
 * without changing the datagen registration structure.</p>
 */
public class CreateCroptopiaBlockTagProvider extends BlockTagsProvider {

    /**
     * Creates the empty block-tag provider used by item-tag datagen.
     *
     * @param output generated-resource destination
     * @param registries registry lookup supplied by datagen
     * @param existingFileHelper validator for referenced external resources
     */
    public CreateCroptopiaBlockTagProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> registries,
            ExistingFileHelper existingFileHelper
    ) {
        super(output, registries, CreateCroptopia.ID, existingFileHelper);
    }

    /** No block tags are required yet. */
    @Override
    public void addTags(HolderLookup.Provider registries) {
        // Intentionally empty.
    }
}
