package org.cyclops.evilcraft.fabric.event;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.resources.Identifier;
import org.cyclops.evilcraft.Reference;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.util.function.Consumer;

/**
 * Rendering of the in-game HUD (client only).
 */
@Environment(EnvType.CLIENT)
public class RenderHudEvent {

    private final GuiGraphicsExtractor guiGraphics;

    public RenderHudEvent(GuiGraphicsExtractor guiGraphics) {
        this.guiGraphics = guiGraphics;
    }

    public GuiGraphicsExtractor getGuiGraphics() {
        return guiGraphics;
    }

    /**
     * After the HUD was rendered.
     */
    public static class Post extends RenderHudEvent {
        public Post(GuiGraphicsExtractor guiGraphics) {
            super(guiGraphics);
        }

        private static int nextId = 0;

        public static void addListener(Consumer<Post> listener) {
            HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(Reference.MOD_ID, "overlay" + (nextId++)),
                    guiGraphics -> listener.accept(new Post(guiGraphics)));
        }
    }
}
