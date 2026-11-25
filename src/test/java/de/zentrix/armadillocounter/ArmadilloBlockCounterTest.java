package de.zentrix.armadillocounter;

import net.minecraft.core.BlockPos;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ArmadilloBlockCounterTest {
    @Test
    void countsEveryArmadilloAtTheExactTargetPosition() {
        var target = new BlockPos(12, 64, -3);
        var occupiedBlocks = List.of(
                new BlockPos(12, 64, -3),
                new BlockPos(12, 64, -3),
                new BlockPos(12, 64, -3)
        );

        assertEquals(3, ArmadilloBlockCounter.countAt(occupiedBlocks, target));
    }

    @Test
    void excludesAdjacentPositionsOnEveryAxis() {
        var target = new BlockPos(12, 64, -3);
        var occupiedBlocks = List.of(
                target,
                target.offset(1, 0, 0),
                target.offset(0, 1, 0),
                target.offset(0, 0, 1)
        );

        assertEquals(1, ArmadilloBlockCounter.countAt(occupiedBlocks, target));
    }

    @Test
    void returnsZeroForNoLoadedArmadillos() {
        assertEquals(0, ArmadilloBlockCounter.countAt(List.of(), BlockPos.ZERO));
    }

    @Test
    void insertsTheCountIntoTheGermanHudLabel() {
        assertEquals(
                "Armadillos auf diesem Block: 17",
                ArmadilloBlockCounter.statusText(17)
        );
    }
}
