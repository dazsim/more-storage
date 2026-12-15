package com.workshopcraft.muchmorestorage.fabric;

//? if fabric {
import com.workshopcraft.muchmorestorage.registry.ModContent;
import net.fabricmc.api.ClientModInitializer;
//? if >=26.4 {
/*import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
*///?} else {
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.entity.EntityRenderers;
//?}
//? if >=26.1 {
import com.workshopcraft.muchmorestorage.MuchMoreStorage;
import com.workshopcraft.muchmorestorage.client.CupboardItemRenderer;
import com.workshopcraft.muchmorestorage.client.CupboardRenderer;
import com.workshopcraft.muchmorestorage.client.KubhalaRenderer;
import com.workshopcraft.muchmorestorage.client.BokwurmRenderer;
import com.workshopcraft.muchmorestorage.client.LadstapelRenderer;
import com.workshopcraft.muchmorestorage.client.GenomskadaRenderer;
import com.workshopcraft.muchmorestorage.client.CrateRenderer;
import com.workshopcraft.muchmorestorage.client.KladkaosRenderer;
import com.workshopcraft.muchmorestorage.client.HjulborgRenderer;
//? if <26.4
import net.minecraft.client.renderer.special.SpecialModelRenderers;
//?} else {
/*import com.workshopcraft.muchmorestorage.client.v1_21.CupboardItemRenderer;
import com.workshopcraft.muchmorestorage.client.v1_21.CupboardRenderer;
import com.workshopcraft.muchmorestorage.client.v1_21.KubhalaRenderer;
import com.workshopcraft.muchmorestorage.client.v1_21.BokwurmRenderer;
import com.workshopcraft.muchmorestorage.client.v1_21.LadstapelRenderer;
import com.workshopcraft.muchmorestorage.client.v1_21.GenomskadaRenderer;
import com.workshopcraft.muchmorestorage.client.v1_21.CrateRenderer;
import com.workshopcraft.muchmorestorage.client.v1_21.KladkaosRenderer;
import com.workshopcraft.muchmorestorage.client.v1_21.HjulborgRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.minecraft.world.item.Item;
*///?}

public class MuchMoreStorageFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        //? if >=26.4 {
        /*// 26.4 renderers and model codecs live in client registries, keyed by the type id
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, MuchMoreStorage.id("cupboard"), (net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider) CupboardRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, MuchMoreStorage.id("kubhala"), (net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider) KubhalaRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, MuchMoreStorage.id("bokwurm"), (net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider) BokwurmRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, MuchMoreStorage.id("ladstapel"), (net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider) LadstapelRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, MuchMoreStorage.id("genomskada"), (net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider) GenomskadaRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, MuchMoreStorage.id("flatpack_crate"), (net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider) CrateRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, MuchMoreStorage.id("kladkaos"), (net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider) KladkaosRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, MuchMoreStorage.id("hjulborg"), (net.minecraft.client.renderer.entity.EntityRendererProvider) HjulborgRenderer::new);
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, MuchMoreStorage.id("kladkaos"), (net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor) (menu, inv, title) -> new com.workshopcraft.muchmorestorage.client.KladkaosScreen((net.minecraft.world.inventory.ChestMenu) menu, inv, title));
        *///?} else {
        BlockEntityRenderers.register(ModContent.CUPBOARD_BE, CupboardRenderer::new);
        BlockEntityRenderers.register(ModContent.KUBHALA_BE, KubhalaRenderer::new);
        BlockEntityRenderers.register(ModContent.BOKWURM_BE, BokwurmRenderer::new);
        BlockEntityRenderers.register(ModContent.LADSTAPEL_BE, LadstapelRenderer::new);
        BlockEntityRenderers.register(ModContent.GENOMSKADA_BE, GenomskadaRenderer::new);
        BlockEntityRenderers.register(ModContent.CRATE_BE, CrateRenderer::new);
        BlockEntityRenderers.register(ModContent.KLADKAOS_BE, KladkaosRenderer::new);
        net.minecraft.client.gui.screens.MenuScreens.register(com.workshopcraft.muchmorestorage.client.KladkaosScreen.type(), com.workshopcraft.muchmorestorage.client.KladkaosScreen::new);
        //? if >=26.1 {
        EntityRenderers.register(ModContent.HJULBORG, HjulborgRenderer::new);
        //?} else {
        /*net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry.register(ModContent.HJULBORG, HjulborgRenderer::new);
        *///?}
        //?}
        //? if >=26.1 {
        //? if >=26.4 {
        /*Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, MuchMoreStorage.id("cupboard"), CupboardItemRenderer.Unbaked.MAP_CODEC);
        *///?} else
        SpecialModelRenderers.ID_MAPPER.put(MuchMoreStorage.id("cupboard"), CupboardItemRenderer.Unbaked.MAP_CODEC);
        //?} else {
        /*for (Item item : CupboardItemRenderer.items())
            BuiltinItemRendererRegistry.INSTANCE.register(item, (stack, mode, pose, buffers, light, overlay) -> CupboardItemRenderer.draw(stack, pose, buffers, light, overlay));
        *///?}
    }
}
//?}
