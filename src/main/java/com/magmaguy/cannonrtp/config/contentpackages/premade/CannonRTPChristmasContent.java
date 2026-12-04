package com.magmaguy.cannonrtp.config.contentpackages.premade;

import com.magmaguy.cannonrtp.config.contentpackages.ContentPackageConfigFields;

import java.util.List;

public class CannonRTPChristmasContent extends ContentPackageConfigFields {
    public CannonRTPChristmasContent() {
        // Name and description match the content_packages file the Nightbreak pack ships,
        // which replaces this default on download, so the setup menu keeps the same text.
        super("cannonrtp_free_christmas",
                true,
                "&cChristmas Cannon",
                List.of("&fInstalls the free Christmas cannon model for CannonRTP.",
                        "&7A festive skin for your cannon, with idle and firing animations."),
                "https://nightbreak.io/content/christmas-cannon-model/",
                "cannonrtp_free_christmas");
        setNightbreakSlug("christmas-cannon-model");
    }
}
