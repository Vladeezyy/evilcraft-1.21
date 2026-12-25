package org.cyclops.evilcraft.fluid;

import org.cyclops.evilcraft.fabric.fluids.SoundActions;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Rarity;
import org.cyclops.evilcraft.fabric.cyclopscore.config.extendedconfig.FluidConfigNeoForge;
import org.cyclops.evilcraft.EvilCraft;
import org.cyclops.evilcraft.RegistryEntries;

/**
 * Config for poison.
 * @author rubensworks
 *
 */
public class PoisonConfig extends FluidConfigNeoForge {

    public PoisonConfig() {
        super(
                EvilCraft._instance,
                "poison",
                fluidConfig -> createDefaultFluid(properties -> properties
                                .bucketItem(RegistryEntries.ITEM_BUCKET_POISON.getKey())
                                .soundEvent(SoundEvents.BUCKET_FILL)
                                .density(1000)
                                .viscosity(1000)
                                .temperature(290)
                                .rarity(Rarity.UNCOMMON)
                                .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
                                .sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)
                                .descriptionId("block.evilcraft.poison"),
                        RegistryEntries.BLOCK_POISON::get)
        );
    }

}
