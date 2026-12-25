package org.cyclops.evilcraft.block;

import net.minecraft.world.level.block.sounds.BlockSoundSets;

import org.cyclops.evilcraft.fabric.event.ModLifecycle;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import org.cyclops.evilcraft.fabric.event.BlockEvent;
import org.cyclops.cyclopscore.config.extendedconfig.BlockConfigCommon;
import org.cyclops.cyclopscore.init.IModBase;
import org.cyclops.evilcraft.EvilCraft;

/**
 * Config for the Stripped Undead Wood.
 * @author rubensworks
 *
 */
public class BlockUndeadWoodStrippedConfig extends BlockConfigCommon<IModBase> {

    public BlockUndeadWoodStrippedConfig() {
        super(
                EvilCraft._instance,
            "undead_wood_stripped",
                (eConfig, properties) -> new RotatedPillarBlock(properties
                        .mapColor(MapColor.TERRACOTTA_ORANGE)
                        .strength(2.0F, 3.0F)
                        .sound(BlockSoundSets.WOOD)) {
                    public int getIgniteOdds(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                        return 5;
                    }

                    public int getBurnOdds(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                        return 20;
                    }
                },
                getDefaultItemConstructor(EvilCraft._instance)
        );
        ModLifecycle.afterRegistries(() -> org.cyclops.evilcraft.fabric.extensions.StrippableBlocks.add(org.cyclops.evilcraft.RegistryEntries.BLOCK_UNDEAD_WOOD.get(), org.cyclops.evilcraft.RegistryEntries.BLOCK_UNDEAD_WOOD_STRIPPED.get()));
    }


}
