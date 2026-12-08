package com.magmaguy.cannonrtp.config.contentpackages.premade;

import com.magmaguy.cannonrtp.config.contentpackages.ContentPackageConfigFields;

import java.util.List;

public class CannonRTPPremiumChristmasContent extends ContentPackageConfigFields {
    public CannonRTPPremiumChristmasContent() {
        // Name and description match the content_packages file the Nightbreak pack ships,
        // which replaces this default on download, so the setup menu keeps the same text.
        super("cannonrtp_premium_christmas",
                true,
                "&6Premium Christmas Cannon",
                List.of("&fInstalls the premium Christmas cannon model for CannonRTP.",
                        "&7A red-and-gold festive cannon on star wheels. Requires premium supporter access."),
                "https://nightbreak.io/content/christmas-cannon-model-premium/",
                "cannonrtp_premium_christmas");
        setNightbreakSlug("christmas-cannon-model-premium");
    }
}
