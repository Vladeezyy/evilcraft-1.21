package org.cyclops.evilcraft.fabric.extensions;

import com.google.common.collect.Maps;
import net.fabricmc.fabric.api.event.player.ItemEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.component.BlockTransformer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.component.BlockTransformers;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.stateproviders.CopyPropertiesProvider;

import java.util.List;
import java.util.Map;

/**
 * Axes on the logs of the mod. Since 26.3 vanilla keeps stripping in one data file, block_transformer/axe.json, that a
 * mod can only replace as a whole, and Fabric API has no registry for it any more (NeoForge: data map "transformables").
 * The use itself is vanilla's (shield in the other hand, adventure mode, statistics, sound, game event).
 */
public final class StrippableBlocks {

    private static final Map<Block, BlockTransformer> STRIPPED = Maps.newIdentityHashMap();

    private StrippableBlocks() {
    }

    public static void add(Block block, Block stripped) {
        if (STRIPPED.isEmpty()) {
            ItemEvents.USE_ON.register(context -> {
                BlockTransformer transformer = STRIPPED.get(context.getLevel().getBlockState(context.getClickedPos()).getBlock());
                if (transformer == null) {
                    return null;
                }
                Holder<BlockTransformer> tool = context.getItemInHand().get(DataComponents.BLOCK_TRANSFORMER);
                // null: go on with the item's own use
                return tool != null && tool.is(BlockTransformers.AXE) ? transformer.transformBlock(context) : null;
            });
        }
        STRIPPED.put(block, new BlockTransformer(List.of(
                BlockTransformer.BlockTransformData.builder(new CopyPropertiesProvider(stripped))
                        .sound(SoundEvents.AXE_STRIP)
                        .itemDamagePerUse(1)
                        .build())));
    }
}
