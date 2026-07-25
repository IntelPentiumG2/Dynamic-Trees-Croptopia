package com.dtteam.dtcroptopia.init;

import com.dtteam.dtcroptopia.DynamicTreesCROPTOPIA;
import com.dtteam.dtcroptopia.trees.NoStrippedBranchFamily;
import com.dtteam.dtcroptopia.trees.NoStrippedBranchPalmFamily;
import com.dtteam.dynamictrees.event.TypeRegistryEvent;
import com.dtteam.dynamictrees.tree.family.Family;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber
public class DTCROPTOPIARegistries {

    @SubscribeEvent
    public static void registerFamilyTypes(final TypeRegistryEvent<Family> event) {
        if (event.isEntryOfType(Family.class)) {
            event.registerType(DynamicTreesCROPTOPIA.location("no_stripped_branch"), NoStrippedBranchFamily.TYPE);
            event.registerType(DynamicTreesCROPTOPIA.location("no_stripped_branch_palm"), NoStrippedBranchPalmFamily.TYPE);
        }
    }

}
