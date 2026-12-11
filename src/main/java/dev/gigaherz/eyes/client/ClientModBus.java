package dev.gigaherz.eyes.client;

import dev.gigaherz.eyes.EyesInTheDarkness;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

@Mod(dist = Dist.CLIENT, value = EyesInTheDarkness.MODID)
public class ClientModBus
{
    private static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS = DependentDeferredRegister.createEntityRenderers(EyesInTheDarkness.MODID);

    static {
        ENTITY_RENDERERS.registerRenderer(EyesInTheDarkness.EYES, EyesRenderer::new);
    }

    public ClientModBus(IEventBus modBus)
    {
        ENTITY_RENDERERS.register(modBus);
    }

    /* *\/
    @Mod.EventBusSubscriber(value= Dist.CLIENT, modid = EyesInTheDarkness.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
    static class Debug
    {
        @SubscribeEvent
        public static void debug_inputEvent(InputEvent.KeyInputEvent event)
        {
            Minecraft mc = Minecraft.getInstance();
            if (InputConstants.isKeyDown(mc.getWindow().getWindow(), GLFW.GLFW_KEY_P))
            {
                JumpscareOverlay.INSTANCE.show(mc.player.getX(), mc.player.getY(), mc.player.getZ());
            }
        }
    }
    /* */
}
