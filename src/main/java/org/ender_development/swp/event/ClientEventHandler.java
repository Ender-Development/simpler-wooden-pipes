/*
 * Copyright (c) 2019-2025 Ender-Development.org
 * SPDX-License-Identifier: GPL-3.0-only
 */
package org.ender_development.swp.event;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.IModel;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.ender_development.simplewoodenpipes.Tags;
import org.ender_development.swp.Registry;
import org.ender_development.swp.SimpleWoodenPipes;
import org.ender_development.swp.client.BakedWoodenVariationModel;

@SideOnly(Side.CLIENT)
public class ClientEventHandler {
    @SubscribeEvent
    public void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation(Registry.PIPE_ITEM, 0, new ModelResourceLocation(Registry.PIPE_ITEM.getRegistryName(), "normal"));
        ModelLoader.setCustomModelResourceLocation(Registry.PUMP_ITEM, 0, new ModelResourceLocation(Registry.PUMP_ITEM.getRegistryName(), "inventory"));
    }

    @SubscribeEvent
    public void onModelBake(ModelBakeEvent event) {
        for (ModelResourceLocation model : event.getModelRegistry().getKeys()) {
            if (!model.getNamespace().equals(Tags.MOD_ID)) {
                continue;
            }

            if (model.getPath().equals("pipe")) {
                replaceWoodenVariationModel(model, Arrays.asList("main", "particle"), event);
            } else if (model.getPath().equals("pump")) {
                replaceWoodenVariationModel(model, Collections.singletonList("pipe"), event);
            }
        }
    }

    private void replaceWoodenVariationModel(ModelResourceLocation modelLocation, List<String> replaceTextures, ModelBakeEvent event) {
        try {
            IModel model = ModelLoaderRegistry.getModel(modelLocation);
            IBakedModel baseModel = event.getModelRegistry().getObject(modelLocation);
            IBakedModel modifiedModel = new BakedWoodenVariationModel(baseModel, model, replaceTextures);
            event.getModelRegistry().putObject(modelLocation, modifiedModel);
        } catch (Exception e) {
            SimpleWoodenPipes.LOGGER.error("Failed to replace model for: {} with exception {}", modelLocation, e);
        }
    }
}
