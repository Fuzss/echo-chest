package fuzs.echochest.common.client;

import fuzs.echochest.common.EchoChest;
import fuzs.echochest.common.client.gui.screens.inventory.EchoChestScreen;
import fuzs.echochest.common.client.renderer.blockentity.EchoChestRenderer;
import fuzs.echochest.common.client.renderer.special.UnbakedEchoChestSpecialRenderer;
import fuzs.echochest.common.init.ModRegistry;
import fuzs.echochest.common.world.level.block.EchoChestBlock;
import fuzs.puzzleslib.common.api.client.core.v1.ClientModConstructor;
import fuzs.puzzleslib.common.api.client.core.v1.context.*;
import fuzs.puzzleslib.common.api.client.gui.v2.tooltip.ItemTooltipRegistry;
import net.minecraft.client.core.registries.ClientRegistries;

public class EchoChestClient implements ClientModConstructor {

    @Override
    public void onClientSetup() {
        ItemTooltipRegistry.BLOCK.registerItemTooltip(EchoChestBlock.class, EchoChestBlock::getDescriptionComponent);
    }

    @Override
    public void onRegisterBuiltInClientContent(BuiltInClientContentContext context) {
        context.registerBlockEntityRenderer(ModRegistry.ECHO_CHEST_BLOCK_ENTITY_TYPE, EchoChestRenderer::new);
        context.registerMenuScreen(ModRegistry.ECHO_CHEST_MENU_TYPE, EchoChestScreen::new);
        context.register(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, "echo_chest",
                UnbakedEchoChestSpecialRenderer.MAP_CODEC);
    }

    @Override
    public void onRegisterLayerDefinitions(LayerDefinitionsContext context) {
        context.registerLayerDefinition(EchoChestRenderer.ECHO_CHEST_MODEL_LAYER_LOCATION,
                EchoChestRenderer::createSingleBodyLayer);
    }

    @Override
    public void onRegisterBuiltInBlockModels(BuiltInBlockModelsContext context) {
        context.registerModelFactory(ModRegistry.ECHO_CHEST_BLOCK.value(),
                UnbakedEchoChestSpecialRenderer.createXmasChest(EchoChestRenderer.ECHO_CHEST_TEXTURE));
    }
}
