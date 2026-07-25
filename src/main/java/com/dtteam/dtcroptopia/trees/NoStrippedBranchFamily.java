package com.dtteam.dtcroptopia.trees;

import com.dtteam.dynamictrees.api.registry.TypedRegistry;
import com.dtteam.dynamictrees.block.branch.BranchBlock;
import com.dtteam.dynamictrees.tree.family.Family;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.Optional;

/**
 * A {@link Family} for trees that have no stripped variant of their log.
 *
 * <p>Dynamic Trees 1.8.0-BETA04 only allocates the stripped branch entry when
 * {@code generate_stripped_branch} is true, but its indexed branch accessors index the branch list
 * without a bounds check, so every {@code getStrippedBranch()} / {@code getPrimitiveStrippedLog()}
 * caller throws for such a family — which takes out data generation. Bounds-checking the accessors
 * makes those calls report "absent", which is what their {@link Optional} return type already
 * promises. Drop this type once Dynamic Trees guards them itself.</p>
 *
 * @see NoStrippedBranchPalmFamily
 */
public class NoStrippedBranchFamily extends Family {

    public static final TypedRegistry.EntryType<Family> TYPE = TypedRegistry.newType(NoStrippedBranchFamily::new);

    public NoStrippedBranchFamily(Identifier name) {
        super(name);
    }

    @Override
    protected Optional<BranchBlock> getBranchBlock(int index) {
        return hasBranch(this, index) ? super.getBranchBlock(index) : Optional.empty();
    }

    @Override
    protected Optional<Item> getBranchItem(int index) {
        return hasBranch(this, index) ? super.getBranchItem(index) : Optional.empty();
    }

    @Override
    public Optional<Block> getPrimitiveLog(int index) {
        return hasBranch(this, index) ? super.getPrimitiveLog(index) : Optional.empty();
    }

    static boolean hasBranch(Family family, int index) {
        return index >= 0 && index < family.getNumberOfValidBranchBlocks();
    }

}
