package org.cyclops.evilcraft.fluid;

import org.cyclops.evilcraft.fabric.fluids.SoundActions;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Rarity;
import org.cyclops.evilcraft.fabric.cyclopscore.config.extendedconfig.FluidConfigNeoForge;
import org.cyclops.evilcraft.EvilCraft;
import org.cyclops.evilcraft.RegistryEntries;

/**
 * Config for blood.
 * @author rubensworks
 *
 */
public class BloodConfig extends FluidConfigNeoForge {

    public BloodConfig() {
        super(
                EvilCraft._instance,
                "blood",
                fluidConfig -> createDefaultFluid(properties -> properties
                                .bucketItem(RegistryEntries.ITEM_BUCKET_BLOOD.getKey())
                                .soundEvent(SoundEvents.BUCKET_FILL)
                                .density(1500)
                                .viscosity(3000)
                                .temperature(309)
                                .rarity(Rarity.COMMON)
                                .supportsBoating(true)
                                .canHydrate(true)
                                .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
                                .sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)
                                .descriptionId("block.evilcraft.blood"),
                        RegistryEntries.BLOCK_BLOOD::get)
        );
    }

}
