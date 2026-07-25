package com.dtteam.dtcroptopia;

import com.dtteam.dynamictrees.block.fruit.Fruit;
import com.dtteam.dynamictrees.block.leaves.LeavesProperties;
import com.dtteam.dynamictrees.block.pod.Pod;
import com.dtteam.dynamictrees.data.GatherDataHelper;
import com.dtteam.dynamictrees.registry.NeoForgeRegistryHandler;
import com.dtteam.dynamictrees.tree.family.Family;
import com.dtteam.dynamictrees.tree.species.Species;
import com.dtteam.dynamictrees.treepack.Resources;
import com.dtteam.dtcroptopia.data.DTCROPTOPIAExtraLangGenerator;
import com.dtteam.dtcroptopia.data.DTCROPTOPIAExtraModelGenerator;
import com.dtteam.dtcroptopia.init.*;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLConstructModEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@Mod(DynamicTreesCROPTOPIA.MOD_ID)

public class DynamicTreesCROPTOPIA {
    public static final String MOD_ID = "dtcroptopia";

    public DynamicTreesCROPTOPIA(IEventBus bus, ModContainer modContainer) {
        bus.addListener(this::commonSetup);
        bus.addListener(this::gatherData);

        DTCROPTOPIABlocks.register(bus);

        NeoForgeRegistryHandler.setup(MOD_ID, bus);
    }

    private void commonSetup(final FMLConstructModEvent event) {
    }

    private void gatherData(final GatherDataEvent.Client event) {
        // GatherDataEvent only fires for mods named in --mod, so Dynamic Trees' own listener
        // does not run here. Flag the loaded tree pack entries for generation ourselves.
        Resources.MANAGER.gatherData();
        GatherDataHelper.addModelGenerator(MOD_ID, new DTCROPTOPIAExtraModelGenerator());
        GatherDataHelper.gatherClientData(MOD_ID, event, new DTCROPTOPIAExtraLangGenerator(),
                //SoilProperties.REGISTRY,
                Family.REGISTRY,
                Species.REGISTRY,
                LeavesProperties.REGISTRY,
                Fruit.REGISTRY,
                Pod.REGISTRY
        );
    }

    public static Identifier location(final String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

}
