package org.cyclops.evilcraft.fabric.cyclopscore.config.configurabletypeaction;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderingRegistry;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariantAttributeHandler;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariantAttributes;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import org.cyclops.cyclopscore.config.configurabletypeaction.ConfigurableTypeActionCommon;
import org.cyclops.evilcraft.fabric.cyclopscore.config.extendedconfig.FluidConfigNeoForge;
import org.cyclops.evilcraft.fabric.cyclopscore.init.ModBaseNeoForge;
import org.cyclops.evilcraft.fabric.fluids.BaseFlowingFluid;
import org.cyclops.evilcraft.fabric.fluids.FluidType;
import org.cyclops.evilcraft.fabric.fluids.SoundActions;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

/**
 * Registers the fluid of a fluid config, its attributes for Fabric's transfer API and, on the
 * client, its rendering.
 * @author rubensworks
 */
public class FluidActionFabric extends ConfigurableTypeActionCommon<FluidConfigNeoForge, Fluid, ModBaseNeoForge<?>> {

    @Override
    public void onRegistriesFilled(FluidConfigNeoForge config) {
        Identifier id = Identifier.fromNamespaceAndPath(config.getMod().getModId(), config.getNamedId());
        BaseFlowingFluid fluid = (BaseFlowingFluid) Registry.register(BuiltInRegistries.FLUID, id, config.getInstance());
        // Until 26.3 the flowing states were a fluid of their own, which saved worlds can still name
        ((MappedRegistry<Fluid>) BuiltInRegistries.FLUID).addAlias(id.withSuffix("_flowing"), id);
        FluidType fluidType = fluid.getFluidType();
        FluidVariantAttributeHandler handler = new FluidVariantAttributeHandler() {
            @Override
            public Component getName(FluidVariant fluidVariant) {
                return Component.translatable(fluidType.getDescriptionId());
            }

            @Override
            public Optional<SoundEvent> getFillSound(FluidVariant variant) {
                return Optional.ofNullable(fluidType.getSound(SoundActions.BUCKET_FILL));
            }

            @Override
            public Optional<SoundEvent> getEmptySound(FluidVariant variant) {
                return Optional.ofNullable(fluidType.getSound(SoundActions.BUCKET_EMPTY));
            }

            @Override
            public int getLightEmission(FluidVariant variant) {
                return fluidType.getLightLevel();
            }

            @Override
            public int getTemperature(FluidVariant variant) {
                return fluidType.getTemperature();
            }

            @Override
            public int getViscosity(FluidVariant variant, @Nullable Level world) {
                return fluidType.getViscosity();
            }
        };
        FluidVariantAttributes.register(fluid, handler);
        if (config.getMod().getModHelpers().getMinecraftHelpers().isClientSide()) {
            registerClient(config, fluid);
        }
        config.onRegistryRegistered();
    }

    @Environment(EnvType.CLIENT)
    protected static void registerClient(FluidConfigNeoForge config, Fluid fluid) {
        FluidRenderingRegistry.register(fluid, new FluidModel.Unbaked(
                new Material(config.getStillTexture()), new Material(config.getFlowTexture()), null, null));
    }
}
