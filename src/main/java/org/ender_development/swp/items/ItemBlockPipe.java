/*
 * Copyright (c) 2019-2026 Ender-Development.org
 * SPDX-License-Identifier: GPL-3.0-only
 */
package org.ender_development.swp.items;

import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.ender_development.swp.Registry;
import org.ender_development.swp.blocks.BlockPipe;
import org.ender_development.swp.config.SWPConfig;
import org.ender_development.swp.utils.Utils;

public class ItemBlockPipe extends ItemBlockWoodenVariation {
    public ItemBlockPipe() {
        super(Registry.PIPE);
    }

    @Override
    public void getSubItems(CreativeTabs tab, NonNullList<ItemStack> items) {
        super.getSubItems(tab, items);

        if (this.isInCreativeTab(tab) && SWPConfig.addRecipes) {
            for (ItemStack stone : BlockPipe.stoneVariants) {
                items.add(this.getWithBaseBlock(stone));
            }
        }
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(@Nonnull ItemStack stack, @Nullable World worldIn, @Nonnull List<String> tooltip, @Nonnull ITooltipFlag flagIn) {
        super.addInformation(stack, worldIn, tooltip, flagIn);
        tooltip.add("");

        if (Utils.isBurnable(this.getBaseBlock(stack))) {
            tooltip.add(TextFormatting.RED + I18n.format("simplewoodenpipes.tooltip.pipe.low_temp_only") + TextFormatting.RESET);
        }

        if (SWPConfig.enablePipeExtraction) {
            ItemStack extractUpgrade = BlockPipe.getExtractionUpgrade();
            tooltip.add(I18n.format("simplewoodenpipes.tooltip.pipe.add_upgrade", TextFormatting.GREEN + extractUpgrade.getDisplayName() + TextFormatting.GRAY));
        }
    }
}
