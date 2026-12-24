package com.goodcontent.railbeetle.client;

import com.goodcontent.railbeetle.RailBeetleRegistries;
import com.goodcontent.railbeetle.entity.RailBeetleEntity;
import toni.sodiumdynamiclights.api.DynamicLightHandler;
import toni.sodiumdynamiclights.api.DynamicLightHandlers;

final class DynamicLightsCompat {
    private DynamicLightsCompat() {}

    static void register() {
        DynamicLightHandlers.registerDynamicLightHandler(RailBeetleRegistries.RAIL_BEETLE_ENTITY.get(),
                new DynamicLightHandler<RailBeetleEntity>() {
                    @Override public int getLuminance(RailBeetleEntity beetle) {
                        return beetle.searchlightOn() ? 15 : 0;
                    }
                    @Override public boolean isWaterSensitive(RailBeetleEntity beetle) { return true; }
                });
    }
}
