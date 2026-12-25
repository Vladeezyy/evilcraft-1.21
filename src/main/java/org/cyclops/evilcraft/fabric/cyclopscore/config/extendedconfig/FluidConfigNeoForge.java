package org.cyclops.evilcraft.fabric.cyclopscore.config.extendedconfig;

import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.material.Fluid;
import org.cyclops.cyclopscore.config.ConfigurableTypeCommon;
import org.cyclops.cyclopscore.config.extendedconfig.ExtendedConfigCommon;
import org.cyclops.evilcraft.fabric.cyclopscore.config.ConfigurableTypes;
import org.cyclops.evilcraft.fabric.cyclopscore.init.ModBaseNeoForge;
import org.cyclops.evilcraft.fabric.fluids.BaseFlowingFluid;
import org.cyclops.evilcraft.fabric.fluids.FluidType;

import javax.annotation.Nullable;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Config for fluids.
 * @author rubensworks
 */
public abstract class FluidConfigNeoForge extends ExtendedConfigCommon<FluidConfigNeoForge, Fluid, ModBaseNeoForge<?>> {

    public FluidConfigNeoForge(ModBaseNeoForge<?> mod, String namedId, Function<FluidConfigNeoForge, ? extends Fluid> elementConstructor) {
        super(mod, namedId, elementConstructor);
    }

    /**
     * Create a default fluid instance.
     * @param propertiesConsumer Consumer to modify the fluid properties.
     * @param block The liquid block supplier, or null if this fluid has no block.
     * @return A new fluid.
     */
    protected static BaseFlowingFluid createDefaultFluid(Consumer<FluidType.Properties> propertiesConsumer, @Nullable Supplier<? extends LiquidBlock> block) {
        FluidType.Properties properties = FluidType.Properties.create();
        propertiesConsumer.accept(properties);
        return new BaseFlowingFluid(new FluidType(properties), block);
    }

    @Override
    public String getTranslationKey() {
        return "block." + getMod().getModId() + ".block_" + getNamedId();
    }

    @Override
    public ConfigurableTypeCommon getConfigurableType() {
        return ConfigurableTypes.FLUID;
    }

    public Identifier getStillTexture() {
        return Identifier.fromNamespaceAndPath(getMod().getModId(), "block/" + getNamedId() + "_still");
    }

    public Identifier getFlowTexture() {
        return Identifier.fromNamespaceAndPath(getMod().getModId(), "block/" + getNamedId() + "_flow");
    }

}
