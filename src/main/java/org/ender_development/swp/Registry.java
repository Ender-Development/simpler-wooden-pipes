/*
 * Copyright (c) 2019-2025 Ender-Development.org
 * SPDX-License-Identifier: GPL-3.0-only
 */
package org.ender_development.swp;

import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Mod;
import org.ender_development.simplewoodenpipes.Tags;
import org.ender_development.swp.blocks.BlockPipe;
import org.ender_development.swp.blocks.BlockPump;
import org.ender_development.swp.items.ItemBlockPipe;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public class Registry {
    public static final CreativeTabs CREATIVETAB = new CreativeTabs(Tags.MOD_ID) {
        @Nonnull
        @Override
        public ItemStack createIcon() {
            return new ItemStack(PUMP);
        }
    };
    public static final Block PIPE = new BlockPipe();
    public static final Item PIPE_ITEM = new ItemBlockPipe().setRegistryName(PIPE.getRegistryName());
    public static final Block PUMP = new BlockPump();
    public static final Item PUMP_ITEM = new ItemBlock(Registry.PUMP).setRegistryName(PUMP.getRegistryName());
}
