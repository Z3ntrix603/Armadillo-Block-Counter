package de.zentrix.armadillocounter;

import net.minecraft.core.BlockPos;

public final class ArmadilloBlockCounter {
    private ArmadilloBlockCounter() {
    }

    public static int countAt(Iterable<BlockPos> occupiedBlocks, BlockPos target) {
        int count = 0;

        for (BlockPos occupiedBlock : occupiedBlocks) {
            if (target.equals(occupiedBlock)) {
                count++;
            }
        }

        return count;
    }

    public static String statusText(int count) {
        return "Armadillos auf diesem Block: " + count;
    }
}
