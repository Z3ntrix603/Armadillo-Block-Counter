package de.zentrix.armadillocounter;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.armadillo.Armadillo;
import net.minecraft.world.phys.EntityHitResult;

import java.util.ArrayList;
import java.util.List;

public final class ArmadilloCounterClient implements ClientModInitializer {
    private static final Identifier HUD_ID = Identifier.fromNamespaceAndPath(
            "armadillo_block_counter",
            "block_count"
    );

    @Override
    public void onInitializeClient() {
        HudElementRegistry.attachElementAfter(
                VanillaHudElements.CROSSHAIR,
                HUD_ID,
                (graphics, deltaTracker) -> renderCount(graphics)
        );
    }

    private static void renderCount(net.minecraft.client.gui.GuiGraphicsExtractor graphics) {
        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player == null || minecraft.level == null) {
            return;
        }

        if (!(minecraft.hitResult instanceof EntityHitResult hitResult)
                || !(hitResult.getEntity() instanceof Armadillo target)) {
            return;
        }

        List<BlockPos> occupiedBlocks = new ArrayList<>();
        for (Entity entity : minecraft.level.entitiesForRendering()) {
            if (entity instanceof Armadillo armadillo) {
                occupiedBlocks.add(armadillo.blockPosition());
            }
        }

        int count = ArmadilloBlockCounter.countAt(occupiedBlocks, target.blockPosition());
        graphics.centeredText(
                minecraft.font,
                ArmadilloBlockCounter.statusText(count),
                graphics.guiWidth() / 2,
                graphics.guiHeight() / 2 + 12,
                0xFFFFFFFF
        );
    }
}
