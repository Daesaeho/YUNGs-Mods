package com.yungnickyoung.minecraft.yungsbridges;

import com.yungnickyoung.minecraft.yungsapi.api.YungAutoRegister;
import com.yungnickyoung.minecraft.yungsbridges.services.Services;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class YungsBridgesCommon {
    public static final String MOD_ID = "yungsbridges";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    public static void init() {
        LOGGER.info("Initialized YUNGs-Bridges v1.21.11-Fabric-6.1.1 (build 20261220-195357Z)");
        YungAutoRegister.scanPackageForAnnotations("com.yungnickyoung.minecraft.yungsbridges.module");
        Services.MODULES.loadModules();
    }
}
