package com.yungnickyoung.minecraft.yungsapi;

import com.yungnickyoung.minecraft.yungsapi.autoregister.AutoRegistrationManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class YungsApiCommon {
    public static final String MOD_ID = "yungsapi";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    public static void init() {
        LOGGER.info("Initialized YUNG's API v1.21.11-Fabric-6.1.4 (build 20261220-180427Z)");
        AutoRegistrationManager.initAutoRegPackage("com.yungnickyoung.minecraft.yungsapi.module");
    }
}
