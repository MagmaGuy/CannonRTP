package com.magmaguy.cannonrtp.config.cannonrtps.premade;

import com.magmaguy.cannonrtp.config.CannonRTPConfigFields;

import java.util.ArrayList;

public class CannonRTPFreeChristmas extends CannonRTPConfigFields {
    public CannonRTPFreeChristmas() {
        super("cannonrtp_free_christmas_cannon",
                true,
                "&cChristmas Cannon",
                new ArrayList<>(),
                null,
                null);
        this.customModel = "cannonrtp_free_christmas";
    }
}
