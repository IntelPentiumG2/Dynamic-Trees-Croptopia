package com.dtteam.dtcroptopia.init;

import com.dtteam.dtcroptopia.DynamicTreesCROPTOPIA;
import com.dtteam.dtcroptopia.blocks.BananaSuckerBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DTCROPTOPIABlocks {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, DynamicTreesCROPTOPIA.MOD_ID);

    // Block properties carry their own registry key since 1.21.2, so the block has to be built
    // from the name the DeferredRegister hands back rather than from a plain supplier.
    public static final DeferredHolder<Block, BananaSuckerBlock> BANANA_SUCKER_BLOCK = BLOCKS.register(
            "banana_sucker",
            registryName -> new BananaSuckerBlock(BlockBehaviour.Properties.of()
                    .setId(ResourceKey.create(Registries.BLOCK, registryName))
                    .mapColor(MapColor.PLANT)
                    .sound(SoundType.GRASS))
    );

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }

}
