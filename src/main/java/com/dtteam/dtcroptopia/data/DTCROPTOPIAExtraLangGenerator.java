package com.dtteam.dtcroptopia.data;

import com.dtteam.dynamictrees.data.DTDataProvider;
import com.dtteam.dynamictrees.data.Generator;

/**
 * Language entries that do not belong to a registry entry, and so are not covered by Dynamic Trees'
 * per-entry language generators. Everything else — species, seed and branch names — comes from the
 * {@code lang_overrides} blocks in the tree pack.
 */
public class DTCROPTOPIAExtraLangGenerator implements Generator<DTDataProvider.Language, String> {

    @Override
    public void generate(DTDataProvider.Language provider, String input, Dependencies dependencies) {
        provider.add("block.dtcroptopia.banana_sucker", "Banana Tree Sucker");
        provider.add("item.dtcroptopia.fruit_seed", "fruit Pip");
        provider.add("species.dtcroptopia.fruit", "fruit");
        provider.add("death.attack.dtcroptopia.falling_fruit.coconut",
                "%1$s was bonked in the head by a falling Coconut");
        provider.add("subtitle.dtcroptopia.falling_fruit.bonk", "Player bonked by fruit");
        provider.add("tooltip.waila.crop_growth", "Maturity: %s");
        provider.add("tooltip.waila.crop_mature", "Ripe");
    }

    @Override
    public Dependencies gatherDependencies(String input) {
        return new Dependencies();
    }

}
