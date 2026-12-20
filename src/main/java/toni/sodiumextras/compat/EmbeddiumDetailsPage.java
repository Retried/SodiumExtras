package toni.sodiumextras.compat;

// 1.19.2 (Forge, Embeddium 0.3): the "Details" page (animated textures, particles, sky, weather, beacon beams, as in
// Sodium Extra) and the JEI/EMI switch, in Embeddium's video settings. Only 1.19.2 has the mixins behind them
// (feature/Details), so this class only exists there; SodiumExtrasClient reaches it by name after EmbeddiumOptionsPage.
//? if <1.20 {
/*import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import me.jellysquid.mods.sodium.client.gui.options.OptionGroup;
import me.jellysquid.mods.sodium.client.gui.options.OptionImpact;
import me.jellysquid.mods.sodium.client.gui.options.OptionImpl;
import me.jellysquid.mods.sodium.client.gui.options.OptionPage;
import me.jellysquid.mods.sodium.client.gui.options.control.TickBoxControl;
import me.jellysquid.mods.sodium.client.gui.options.storage.OptionStorage;
import net.minecraft.network.chat.Component;
import org.embeddedt.embeddium.api.OptionGUIConstructionEvent;
import org.embeddedt.embeddium.client.gui.options.OptionIdentifier;
import toni.sodiumextras.ExtrasConfig;
import toni.sodiumextras.ExtrasConfig.BoolValue;
import toni.sodiumextras.SodiumExtras;
import toni.sodiumextras.platform.Platform;

public final class EmbeddiumDetailsPage {
    private static final OptionStorage<Object> STORAGE = new OptionStorage<>() {
        private final Object data = new Object();

        @Override
        public Object getData() {
            return this.data;
        }

        @Override
        public void save() {
            ExtrasConfig.save();
        }
    };

    private EmbeddiumDetailsPage() {
    }

    public static void register() {
        boolean recipeViewer = Platform.get().isModLoaded("jei") || Platform.get().isModLoaded("emi");
        OptionGUIConstructionEvent.BUS.addListener(event -> {
            List<OptionGroup> groups = new ArrayList<>();
            groups.add(group("animations",
                toggle("animations", "animations.all", ExtrasConfig.animations, OptionImpact.MEDIUM),
                toggle("animate_water", "animations.water", ExtrasConfig.animateWater, OptionImpact.LOW),
                toggle("animate_lava", "animations.lava", ExtrasConfig.animateLava, OptionImpact.LOW),
                toggle("animate_fire", "animations.fire", ExtrasConfig.animateFire, OptionImpact.LOW),
                toggle("animate_portal", "animations.portal", ExtrasConfig.animatePortal, OptionImpact.LOW),
                toggle("animate_blocks", "animations.blocks", ExtrasConfig.animateBlocks, OptionImpact.MEDIUM)));
            groups.add(group("particles",
                toggle("particles", "particles.all", ExtrasConfig.particles, OptionImpact.MEDIUM),
                toggle("rain_splash", "particles.rainsplash", ExtrasConfig.rainSplashParticles, OptionImpact.LOW),
                toggle("block_break", "particles.blockbreak", ExtrasConfig.blockBreakParticles, OptionImpact.LOW),
                toggle("block_hit", "particles.blockhit", ExtrasConfig.blockHitParticles, OptionImpact.LOW)));
            groups.add(group("sky",
                toggle("show_sky", "sky.sky", ExtrasConfig.sky, OptionImpact.LOW),
                toggle("show_stars", "sky.stars", ExtrasConfig.stars, OptionImpact.LOW),
                toggle("show_sun", "sky.sun", ExtrasConfig.sun, null),
                toggle("show_moon", "sky.moon", ExtrasConfig.moon, null)));
            groups.add(group("world_details",
                toggle("weather", "weather", ExtrasConfig.weather, OptionImpact.MEDIUM),
                toggle("beacon_beams", "beaconbeams", ExtrasConfig.beaconBeams, OptionImpact.LOW)));
            if (recipeViewer) {
                groups.add(group("recipe_viewers", toggle("hide_recipe_list", "recipeviewers.hide", ExtrasConfig.hideRecipeListUntilSearching, null)));
            }
            event.addPage(new OptionPage(OptionIdentifier.create(SodiumExtras.MOD_ID, "details"), text("details.page"), ImmutableList.copyOf(groups)));
        });
    }

    private static Component text(String key) {
        return Component.translatable("sodium.extras.options." + key);
    }

    // Group ids get their own prefix: Embeddium refuses a group and an option with the same id ("animations").
    private static OptionGroup group(String path, OptionImpl<?, ?>... options) {
        OptionGroup.Builder builder = OptionGroup.createBuilder().setId(OptionIdentifier.create(SodiumExtras.MOD_ID, "details_" + path));
        for (OptionImpl<?, ?> option : options) builder.add(option);
        return builder.build();
    }

    private static OptionImpl<Object, Boolean> toggle(String path, String key, BoolValue value, OptionImpact impact) {
        OptionImpl.Builder<Object, Boolean> builder = OptionImpl.createBuilder(Boolean.class, STORAGE)
            .setId(OptionIdentifier.create(SodiumExtras.MOD_ID, path, Boolean.class))
            .setName(text(key + ".title"))
            .setTooltip(text(key + ".desc"))
            .setControl(TickBoxControl::new)
            .setBinding((s, v) -> value.set(v), s -> value.get());
        if (impact != null) builder.setImpact(impact);
        return builder.build();
    }
}
*///?}
