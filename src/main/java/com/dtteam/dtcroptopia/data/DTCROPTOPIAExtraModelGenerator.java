package com.dtteam.dtcroptopia.data;

import com.dtteam.dtcroptopia.DynamicTreesCROPTOPIA;
import com.dtteam.dtcroptopia.init.DTCROPTOPIABlocks;
import com.dtteam.dynamictrees.data.BiGenerator;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;

/**
 * Block state definitions for blocks this mod registers itself rather than through a Dynamic Trees
 * registry, which the per-entry generators therefore never see.
 */
public class DTCROPTOPIAExtraModelGenerator implements BiGenerator<BlockModelGenerators, ItemModelGenerators, String> {

    @Override
    public void generate(BlockModelGenerators blockModels, ItemModelGenerators itemModels, String input, Dependencies deps) {
        // The sucker has a hand-authored model; only the facing dispatch is generated. It has no
        // BlockItem of its own (asItem() hands back the banana seed), so there is no item model.
        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(
                                DTCROPTOPIABlocks.BANANA_SUCKER_BLOCK.get(),
                                BlockModelGenerators.plainVariant(
                                        DynamicTreesCROPTOPIA.location("block/banana_sucker")))
                        .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING_ALT)
        );
    }

    @Override
    public Dependencies gatherDependencies(String input) {
        return new Dependencies();
    }

}
