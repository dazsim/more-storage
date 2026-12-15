package com.workshopcraft.muchmorestorage.neoforge;

//? if neoforge {
/*import com.workshopcraft.muchmorestorage.MuchMoreStorage;
import com.workshopcraft.muchmorestorage.registry.ModContent;
//? if >=26.1 {
import com.workshopcraft.muchmorestorage.client.CupboardItemRenderer;
import com.workshopcraft.muchmorestorage.client.CupboardRenderer;
import com.workshopcraft.muchmorestorage.client.KubhalaRenderer;
import com.workshopcraft.muchmorestorage.client.BokwurmRenderer;
import com.workshopcraft.muchmorestorage.client.LadstapelRenderer;
import com.workshopcraft.muchmorestorage.client.GenomskadaRenderer;
import com.workshopcraft.muchmorestorage.client.CrateRenderer;
import com.workshopcraft.muchmorestorage.client.KladkaosRenderer;
import com.workshopcraft.muchmorestorage.client.HjulborgRenderer;
//?} else {
/^import com.workshopcraft.muchmorestorage.client.v1_21.CupboardItemRenderer;
import com.workshopcraft.muchmorestorage.client.v1_21.CupboardRenderer;
import com.workshopcraft.muchmorestorage.client.v1_21.KubhalaRenderer;
import com.workshopcraft.muchmorestorage.client.v1_21.BokwurmRenderer;
import com.workshopcraft.muchmorestorage.client.v1_21.LadstapelRenderer;
import com.workshopcraft.muchmorestorage.client.v1_21.GenomskadaRenderer;
import com.workshopcraft.muchmorestorage.client.v1_21.CrateRenderer;
import com.workshopcraft.muchmorestorage.client.v1_21.KladkaosRenderer;
import com.workshopcraft.muchmorestorage.client.v1_21.HjulborgRenderer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
^///?}
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(value = MuchMoreStorage.MOD_ID, dist = Dist.CLIENT)
public class MuchMoreStorageNeoForgeClient {
    public MuchMoreStorageNeoForgeClient(IEventBus modBus) {
        //? if >=26.4 {
        /^// 26.4 renderers, menu screens and model codecs live in client registries, keyed by the type id
        modBus.addListener((net.neoforged.neoforge.registries.RegisterEvent e) -> {
            e.register(net.minecraft.client.core.registries.ClientRegistries.BLOCK_ENTITY_RENDERER, MuchMoreStorage.id("cupboard"), () -> (net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider) CupboardRenderer::new);
            e.register(net.minecraft.client.core.registries.ClientRegistries.BLOCK_ENTITY_RENDERER, MuchMoreStorage.id("kubhala"), () -> (net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider) KubhalaRenderer::new);
            e.register(net.minecraft.client.core.registries.ClientRegistries.BLOCK_ENTITY_RENDERER, MuchMoreStorage.id("bokwurm"), () -> (net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider) BokwurmRenderer::new);
            e.register(net.minecraft.client.core.registries.ClientRegistries.BLOCK_ENTITY_RENDERER, MuchMoreStorage.id("ladstapel"), () -> (net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider) LadstapelRenderer::new);
            e.register(net.minecraft.client.core.registries.ClientRegistries.BLOCK_ENTITY_RENDERER, MuchMoreStorage.id("genomskada"), () -> (net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider) GenomskadaRenderer::new);
            e.register(net.minecraft.client.core.registries.ClientRegistries.BLOCK_ENTITY_RENDERER, MuchMoreStorage.id("flatpack_crate"), () -> (net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider) CrateRenderer::new);
            e.register(net.minecraft.client.core.registries.ClientRegistries.BLOCK_ENTITY_RENDERER, MuchMoreStorage.id("kladkaos"), () -> (net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider) KladkaosRenderer::new);
            e.register(net.minecraft.client.core.registries.ClientRegistries.ENTITY_RENDERER, MuchMoreStorage.id("hjulborg"), () -> (net.minecraft.client.renderer.entity.EntityRendererProvider) HjulborgRenderer::new);
            e.register(net.minecraft.client.core.registries.ClientRegistries.MENU_SCREEN, MuchMoreStorage.id("kladkaos"), () -> (net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor) (menu, inv, title) -> new com.workshopcraft.muchmorestorage.client.KladkaosScreen((net.minecraft.world.inventory.ChestMenu) menu, inv, title));
            e.register(net.minecraft.client.core.registries.ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, MuchMoreStorage.id("cupboard"), () -> CupboardItemRenderer.Unbaked.MAP_CODEC);
        });
        ^///?} else {
        modBus.addListener((net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterRenderers e) -> e.registerBlockEntityRenderer(ModContent.CUPBOARD_BE, CupboardRenderer::new));
        modBus.addListener((net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterRenderers e) -> e.registerBlockEntityRenderer(ModContent.KUBHALA_BE, KubhalaRenderer::new));
        modBus.addListener((net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterRenderers e) -> e.registerBlockEntityRenderer(ModContent.BOKWURM_BE, BokwurmRenderer::new));
        modBus.addListener((net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterRenderers e) -> e.registerBlockEntityRenderer(ModContent.LADSTAPEL_BE, LadstapelRenderer::new));
        modBus.addListener((net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterRenderers e) -> e.registerBlockEntityRenderer(ModContent.GENOMSKADA_BE, GenomskadaRenderer::new));
        modBus.addListener((net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterRenderers e) -> e.registerBlockEntityRenderer(ModContent.CRATE_BE, CrateRenderer::new));
        modBus.addListener((net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterRenderers e) -> e.registerBlockEntityRenderer(ModContent.KLADKAOS_BE, KladkaosRenderer::new));
        modBus.addListener((net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterRenderers e) -> e.registerEntityRenderer(ModContent.HJULBORG, HjulborgRenderer::new));
        modBus.addListener((net.neoforged.neoforge.client.event.RegisterMenuScreensEvent e) -> e.register(com.workshopcraft.muchmorestorage.client.KladkaosScreen.type(), com.workshopcraft.muchmorestorage.client.KladkaosScreen::new));
        //? if >=26.1 {
        modBus.addListener((net.neoforged.neoforge.client.event.RegisterSpecialModelRendererEvent e) -> e.register(MuchMoreStorage.id("cupboard"), CupboardItemRenderer.Unbaked.MAP_CODEC));
        //?} else {
        /^modBus.addListener((RegisterClientExtensionsEvent e) -> e.registerItem(new IClientItemExtensions() {
            private BlockEntityWithoutLevelRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (renderer == null) renderer = new CupboardItemRenderer();
                return renderer;
            }
        }, CupboardItemRenderer.items().toArray(Item[]::new)));
        ^///?}
        //?}
    }
}
*///?}
