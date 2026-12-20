package toni.sodiumextras;

import toni.sodiumextras.platform.Platform;

/** Client-only setup, called by each loader's client entry after {@link SodiumExtras#init}. Never runs on a dedicated server. */
public final class SodiumExtrasClient {
    private SodiumExtrasClient() {
    }

    public static void init() {
        ExtrasConfig.load();

        // The settings pages: through Embeddium's own options API on Forge, through Sodium Options API elsewhere
        // (both reached by name: the mods are optional at run time).
        boolean forge = "forge".equals(Platform.get().loader());
        String pages = forge ? "toni.sodiumextras.compat.EmbeddiumOptionsPage" : "toni.sodiumextras.compat.OptionsPage";
        if (Platform.get().isModLoaded(forge ? "embeddium" : "sodium_options_api")) {
            try {
                Class.forName(pages).getMethod("register").invoke(null);
                if (forge) registerDetailsPage();
            } catch (ReflectiveOperationException | LinkageError e) {
                SodiumExtras.LOG.warn("Could not add the settings pages to the video settings", e);
            }
        } else {
            SodiumExtras.LOG.info("{} is not installed: settings are in config/{} only", forge ? "Embeddium" : "Sodium Options API", ExtrasConfig.FILE_NAME);
        }

        SodiumExtras.LOG.info("{} client ready", SodiumExtras.NAME);
    }

    // The "Details" page: only built for 1.19.2 (the class is missing on the other targets).
    private static void registerDetailsPage() throws ReflectiveOperationException {
        Class<?> details;
        try {
            details = Class.forName("toni.sodiumextras.compat.EmbeddiumDetailsPage");
        } catch (ClassNotFoundException e) {
            return;
        }
        details.getMethod("register").invoke(null);
    }
}
