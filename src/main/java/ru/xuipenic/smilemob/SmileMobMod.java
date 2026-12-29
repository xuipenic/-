package ru.xuipenic.smilemob;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SmileMobMod implements ModInitializer {
    public static final String MOD_ID = "smile_mob";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Smile Mob is loading! Keep smiling :)");
    }
}
