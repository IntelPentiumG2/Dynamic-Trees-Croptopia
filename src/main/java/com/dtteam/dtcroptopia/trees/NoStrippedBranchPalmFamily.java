package com.dtteam.dtcroptopia.trees;

import com.dtteam.dynamictrees.api.registry.TypedRegistry;
import com.dtteam.dynamictrees.block.branch.BranchBlock;
import com.dtteam.dynamictrees.tree.family.Family;
import com.dtteam.dynamictrees.tree.family.PalmFamily;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.Optional;

/**
 * {@link PalmFamily} counterpart of {@link NoStrippedBranchFamily}, for palms that have no stripped
 * variant of their log. See that class for why the guard is needed.
 */
public class NoStrippedBranchPalmFamily extends PalmFamily {

    public static final TypedRegistry.EntryType<Family> TYPE = TypedRegistry.newType(NoStrippedBranchPalmFamily::new);

    public NoStrippedBranchPalmFamily(Identifier name) {
        super(name);
    }

    @Override
    protected Optional<BranchBlock> getBranchBlock(int index) {
        return NoStrippedBranchFamily.hasBranch(this, index) ? super.getBranchBlock(index) : Optional.empty();
    }

    @Override
    protected Optional<Item> getBranchItem(int index) {
        return NoStrippedBranchFamily.hasBranch(this, index) ? super.getBranchItem(index) : Optional.empty();
    }

    @Override
    public Optional<Block> getPrimitiveLog(int index) {
        return NoStrippedBranchFamily.hasBranch(this, index) ? super.getPrimitiveLog(index) : Optional.empty();
    }

}
