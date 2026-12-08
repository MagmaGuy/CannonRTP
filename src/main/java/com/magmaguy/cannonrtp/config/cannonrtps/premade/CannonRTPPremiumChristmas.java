package com.magmaguy.cannonrtp.config.cannonrtps.premade;

import com.magmaguy.cannonrtp.config.CannonRTPConfigFields;

import java.util.ArrayList;

public class CannonRTPPremiumChristmas extends CannonRTPConfigFields {
    public CannonRTPPremiumChristmas() {
        super("cannonrtp_premium_christmas_cannon",
                true,
                "&6Premium Christmas Cannon",
                new ArrayList<>(),
                null,
                null);
        this.customModel = "cannonrtp_premium_christmas";
    }
}
