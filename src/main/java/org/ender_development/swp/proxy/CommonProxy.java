/*
 * Copyright (c) 2019-2026 Ender-Development.org
 * SPDX-License-Identifier: GPL-3.0-only
 */
package org.ender_development.swp.proxy;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.ender_development.swp.config.CfgParser;
import org.ender_development.swp.config.SWPConfig;
import org.ender_development.swp.event.CommonEventHandler;
import org.ender_development.swp.utils.Utils;

public class CommonProxy implements IProxy {
    public static CfgParser.ConfigItem DEFAULT_MATERIAL;

    @Override
    public void preInit(FMLPreInitializationEvent event) {
        // Common pre-initialization logic
        MinecraftForge.EVENT_BUS.register(new CommonEventHandler());
    }

    @Override
    public void init(FMLInitializationEvent event) {
        // Common initialization logic
        DEFAULT_MATERIAL = new CfgParser.ConfigItem(SWPConfig.defaultBaseBlock);
    }

    @Override
    public void postInit(FMLPostInitializationEvent event) {
        // Common post-initialization logic
        Utils.whitelist.init();
        Utils.blacklist.init();
    }
}
