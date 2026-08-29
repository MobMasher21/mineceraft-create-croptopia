package com.mobmasher21.create_croptopia.datagen;

import com.mobmasher21.create_croptopia.AllFluidTags;
import com.mobmasher21.create_croptopia.AllFluids;
import com.mobmasher21.create_croptopia.CreateCroptopia;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.FluidTagsProvider;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

/**
 * Generates composed fluid tags used by Create: Croptopia Factories recipes.
 *
 * <p>Registrate generates each fluid's identity tag during registration. This
 * provider combines those identity tags into semantic groups without coupling
 * recipe-specific relationships to {@code FluidDefinition}.</p>
 */
public class CreateCroptopiaFluidTagProvider extends FluidTagsProvider {

    /**
     * Creates the fluid-tag provider.
     *
     * @param output generated-resource destination
     * @param registries registry lookup supplied by datagen
     * @param existingFileHelper validator for referenced external tags
     */
    public CreateCroptopiaFluidTagProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> registries,
            ExistingFileHelper existingFileHelper
    ) {
        super(output, registries, CreateCroptopia.ID, existingFileHelper);
    }

    /**
     * Populates every composed fluid tag owned by Create: Croptopia Factories.
     *
     * @param registries available game and mod registries
     */
    @Override
    public void addTags(HolderLookup.Provider registries) {
        addMilkTag();
        addJamTag();
    }

    /**
     * Includes NeoForge-compatible dairy milk and Create: Croptopia Factories soy milk.
     */
    private void addMilkTag() {
        tag(AllFluidTags.MILK)
                .addTag(Tags.Fluids.MILK)
                .addTag(AllFluids.SOY_MILK.identityTag());
    }

    /**
     * Includes every registered jam flavor in the general-purpose jam group.
     */
    private void addJamTag() {
        tag(AllFluidTags.JAMS)
                .addTag(AllFluids.APRICOT_JAM.identityTag())
                .addTag(AllFluids.BLACKBERRY_JAM.identityTag())
                .addTag(AllFluids.BLUEBERRY_JAM.identityTag())
                .addTag(AllFluids.CHERRY_JAM.identityTag())
                .addTag(AllFluids.ELDERBERRY_JAM.identityTag())
                .addTag(AllFluids.GRAPE_JAM.identityTag())
                .addTag(AllFluids.PEACH_JAM.identityTag())
                .addTag(AllFluids.RASPBERRY_JAM.identityTag())
                .addTag(AllFluids.STRAWBERRY_JAM.identityTag());
    }
}
