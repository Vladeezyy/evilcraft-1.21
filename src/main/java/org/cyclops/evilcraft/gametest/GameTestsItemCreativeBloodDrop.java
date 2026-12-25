package org.cyclops.evilcraft.gametest;

import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluids;
import org.cyclops.evilcraft.fabric.capabilities.Capabilities;
import org.cyclops.evilcraft.fabric.transfer.ResourceHandler;
import org.cyclops.evilcraft.fabric.transfer.ItemAccess;
import org.cyclops.evilcraft.fabric.transfer.FluidResource;
import org.cyclops.evilcraft.fabric.transfer.Transaction;
import org.cyclops.cyclopscore.gametest.GameTest;
import org.cyclops.evilcraft.Reference;
import org.cyclops.evilcraft.RegistryEntries;

public class GameTestsItemCreativeBloodDrop {

    public static final String TEMPLATE_EMPTY = Reference.MOD_ID + ":empty10";

    @GameTest(template = TEMPLATE_EMPTY, timeoutTicks = 100)
    public void testCreativeBloodDropExtractOnlyBlood(GameTestHelper helper) {
        ItemStack itemStack = new ItemStack(RegistryEntries.ITEM_CREATIVE_BLOOD_DROP);
        ResourceHandler<FluidResource> handler = Capabilities.Fluid.ITEM.getCapability(itemStack, ItemAccess.forStack(itemStack));

        try (var tx = Transaction.openRoot()) {
            helper.assertValueEqual(handler.extract(0, FluidResource.of(RegistryEntries.FLUID_BLOOD), 1000, tx), 1000, "Extracted blood");
            helper.assertValueEqual(handler.extract(0, FluidResource.of(Fluids.LAVA), 1000, tx), 0, "Extracted lava");
        }

        helper.succeed();
    }

}
