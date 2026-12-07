package com.emc.emcforge;

import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(EMCTestForgeMod.MOD_ID)
public class EMCTestForgeMod {
    public static final String MOD_ID = "emcforge";
    private static final Logger LOGGER = LogUtils.getLogger();

    public EMCTestForgeMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        LOGGER.info("{} 已加载（Minecraft {}）", MOD_ID, "1.20.1");
    }
}
