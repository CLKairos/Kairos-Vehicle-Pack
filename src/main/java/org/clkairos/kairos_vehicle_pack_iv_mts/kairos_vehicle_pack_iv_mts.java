package org.clkairos.kairos_vehicle_pack_iv_mts;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(kairos_vehicle_pack_iv_mts.MOD_ID)
public class kairos_vehicle_pack_iv_mts {
    public static final String MOD_ID = "kairos_vehicle_pack_iv_mts";

    public kairos_vehicle_pack_iv_mts(IEventBus modEventBus) {
        // Vehicle pack initialization
        // IV will automatically load jsondefs from assets/kairos_vehicle_pack_iv_mts/jsondefs/
    }
}