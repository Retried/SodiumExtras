package toni.sodiumextras.compat;

// Forge (1.19.2, 1.20.1): Embeddium 0.3 has its own options API (OptionGUIConstructionEvent), so the pages need no
// other library there. The same pages as OptionsPage (Sodium Options API), which the other loaders use.
//? if forge {
/*import com.google.common.collect.ImmutableList;
import java.util.Locale;
import java.util.function.Function;
import java.util.function.IntFunction;
import me.jellysquid.mods.sodium.client.gui.options.OptionGroup;
import me.jellysquid.mods.sodium.client.gui.options.OptionImpact;
import me.jellysquid.mods.sodium.client.gui.options.OptionImpl;
import me.jellysquid.mods.sodium.client.gui.options.OptionPage;
import me.jellysquid.mods.sodium.client.gui.options.control.CyclingControl;
import me.jellysquid.mods.sodium.client.gui.options.control.SliderControl;
import me.jellysquid.mods.sodium.client.gui.options.control.TickBoxControl;
import me.jellysquid.mods.sodium.client.gui.options.storage.OptionStorage;
import net.minecraft.network.chat.Component;
import org.embeddedt.embeddium.api.OptionGUIConstructionEvent;
import org.embeddedt.embeddium.client.gui.options.OptionIdentifier;
import toni.sodiumextras.ExtrasConfig;
import toni.sodiumextras.ExtrasConfig.BoolValue;
import toni.sodiumextras.ExtrasConfig.DoubleValue;
import toni.sodiumextras.ExtrasConfig.EnumValue;
import toni.sodiumextras.ExtrasConfig.IntValue;
import toni.sodiumextras.SodiumExtras;
import toni.sodiumextras.feature.Fullscreen;

// The pages in Embeddium's video settings. Only loaded when Embeddium is installed (SodiumExtrasClient reaches it by name).
public final class EmbeddiumOptionsPage {
    // Every option writes config/sodiumextras-client.toml when Embeddium applies the changes.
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

    private static final IntFunction<Component> BLOCKS = value -> Component.translatable("sodium.extras.options.blocks", value);
    private static final IntFunction<Component> PERCENT = value -> Component.literal(value + "%");

    private EmbeddiumOptionsPage() {
    }

    public static void register() {
        OptionGUIConstructionEvent.BUS.addListener(event -> {
            event.addPage(page("general", "general.page",
                group("screen",
                    OptionImpl.createBuilder(ExtrasConfig.FullScreenMode.class, STORAGE)
                        .setId(OptionIdentifier.create(SodiumExtras.MOD_ID, "fullscreen", ExtrasConfig.FullScreenMode.class))
                        .setName(text("screen.title"))
                        .setTooltip(text("screen.desc"))
                        .setControl(option -> new CyclingControl<>(option, ExtrasConfig.FullScreenMode.class, new Component[] {
                            text("screen.windowed"), text("screen.borderless"), Component.translatable("options.fullscreen")
                        }))
                        .setBinding((s, mode) -> Fullscreen.set(mode), s -> Fullscreen.current())
                        .build(),
                    enumOption("f11", "others.borderless.attachmode", ExtrasConfig.AttachMode.class, ExtrasConfig.borderlessAttachModeF11,
                        mode -> text("common." + mode.name().toLowerCase(Locale.ROOT)), null)),
                group("fps",
                    enumOption("fps_display", "displayfps", ExtrasConfig.FPSDisplayMode.class, ExtrasConfig.fpsDisplayMode,
                        mode -> text("common." + mode.name().toLowerCase(Locale.ROOT)), OptionImpact.LOW),
                    enumOption("fps_system", "displayfps.system", ExtrasConfig.FPSDisplaySystemMode.class, ExtrasConfig.fpsDisplaySystemMode,
                        mode -> switch (mode) {
                            case OFF -> text("common.off");
                            case ON -> text("common.on");
                            case GPU -> text("displayfps.system.gpu");
                            case RAM -> text("displayfps.system.ram");
                        }, null),
                    enumOption("fps_gravity", "displayfps.gravity", ExtrasConfig.FPSDisplayGravity.class, ExtrasConfig.fpsDisplayGravity,
                        gravity -> text("displayfps.gravity." + gravity.name().toLowerCase(Locale.ROOT)), null),
                    intOption("fps_margin", "displayfps.margin", ExtrasConfig.fpsDisplayMargin, 0, 48, 1, value -> Component.literal(value + "px"), null),
                    toggle("fps_shadow", "displayfps.shadow", ExtrasConfig.fpsDisplayShadow, null))));

            event.addPage(page("quality", "quality.page",
                group("world",
                    toggle("fog", "fog", ExtrasConfig.fog, OptionImpact.LOW),
                    intOption("cloud_height", "clouds.height", ExtrasConfig.cloudsHeight, 64, 364, 4, BLOCKS, null)),
                group("text",
                    toggle("font_shadows", "fontshadow", ExtrasConfig.fontShadows, OptionImpact.VARIES),
                    toggle("fast_language_reload", "others.languagescreen.fastreload", ExtrasConfig.fastLanguageReload, null)),
                group("zoom",
                    enumOption("zoom_key_mode", "zoom.keymode", ExtrasConfig.ZoomKeyMode.class, ExtrasConfig.zoomKeyMode,
                        mode -> text("zoom.keymode." + mode.name().toLowerCase(Locale.ROOT)), null),
                    intOption("zoom_level", "zoom.level", ExtrasConfig.zoomLevel, 2, 50, 1, value -> Component.literal(value + "x"), null),
                    enumOption("zoom_transition", "zoom.transition", ExtrasConfig.ZoomTransition.class, ExtrasConfig.zoomTransition,
                        mode -> mode == ExtrasConfig.ZoomTransition.OFF ? text("common.off") : text("zoom.transition." + mode.name().toLowerCase(Locale.ROOT)), null),
                    toggle("zoom_scrolling", "zoom.scrolling", ExtrasConfig.zoomScrolling, null),
                    toggle("zoom_lower_sensitivity", "zoom.sensitivity", ExtrasConfig.zoomLowerSensitivity, null),
                    enumOption("zoom_cinematic", "zoom.cinematic", ExtrasConfig.ZoomCinematic.class, ExtrasConfig.zoomCinematicCamera,
                        mode -> mode == ExtrasConfig.ZoomCinematic.OFF ? text("common.off") : text("zoom.cinematic." + mode.name().toLowerCase(Locale.ROOT)), null))));

            event.addPage(page("darkness", "darkness.page",
                group("mode",
                    enumOption("darkness_mode", "darkness.mode", ExtrasConfig.DarknessMode.class, ExtrasConfig.darknessMode,
                        mode -> switch (mode) {
                            case PITCH_BLACK -> text("darkness.mode.pitchblack");
                            case TOTAL_DARKNESS -> text("darkness.mode.reallydark");
                            case DARK -> text("darkness.mode.dark");
                            case DIM -> text("darkness.mode.dim");
                            case OFF -> Component.translatable("options.off");
                        }, null),
                    toggle("darkness_no_skylight", "darkness.noskylight", ExtrasConfig.darknessOnNoSkyLight, null)),
                group("dimensions",
                    toggle("darkness_others", "darkness.others", ExtrasConfig.darknessByDefault, null),
                    toggle("darkness_overworld", "darkness.overworld", ExtrasConfig.darknessOnOverworld, null)),
                group("nether",
                    toggle("darkness_nether", "darkness.nether", ExtrasConfig.darknessOnNether, null),
                    percent("darkness_nether_fog", "darkness.nether.brightness", ExtrasConfig.darknessNetherFogBright)),
                group("end",
                    toggle("darkness_end", "darkness.end", ExtrasConfig.darknessOnEnd, null),
                    percent("darkness_end_fog", "darkness.end.brightness", ExtrasConfig.darknessEndFogBright)),
                group("moon",
                    toggle("darkness_block_light_only", "darkness.blocklightonly", ExtrasConfig.darknessBlockLightOnly, null),
                    toggle("darkness_moon_phase", "darkness.moonphase", ExtrasConfig.darknessAffectedByMoonPhase, null),
                    percent("darkness_new_moon", "darkness.moonphase.fresh", ExtrasConfig.darknessNewMoonBright),
                    percent("darkness_full_moon", "darkness.moonphase.full", ExtrasConfig.darknessFullMoonBright))));

            event.addPage(page("culling", "culling.page",
                group("entities",
                    toggle("entity_culling", "culling.entity", ExtrasConfig.entityDistanceCulling, OptionImpact.HIGH),
                    squared("entity_distance", "culling.entity.distance.horizontal", ExtrasConfig.entityCullingDistanceX, 16, 192, 8),
                    intOption("entity_distance_vertical", "culling.entity.distance.vertical", ExtrasConfig.entityCullingDistanceY, 16, 64, 4, BLOCKS, null)),
                group("block_entities",
                    toggle("block_entity_culling", "culling.tiles", ExtrasConfig.tileEntityDistanceCulling, OptionImpact.HIGH),
                    squared("block_entity_distance", "culling.tile.distance.horizontal", ExtrasConfig.tileEntityCullingDistanceX, 16, 256, 8),
                    intOption("block_entity_distance_vertical", "culling.tile.distance.vertical", ExtrasConfig.tileEntityCullingDistanceY, 16, 64, 4, BLOCKS, null))));
        });
    }

    private static Component text(String key) {
        return Component.translatable("sodium.extras.options." + key);
    }

    private static OptionPage page(String path, String key, OptionGroup... groups) {
        return new OptionPage(OptionIdentifier.create(SodiumExtras.MOD_ID, path), text(key), ImmutableList.copyOf(groups));
    }

    private static OptionGroup group(String path, OptionImpl<?, ?>... options) {
        OptionGroup.Builder builder = OptionGroup.createBuilder().setId(OptionIdentifier.create(SodiumExtras.MOD_ID, path));
        for (OptionImpl<?, ?> option : options) builder.add(option);
        return builder.build();
    }

    private static <T> OptionImpl.Builder<Object, T> builder(Class<T> type, String path, String key, OptionImpact impact) {
        OptionImpl.Builder<Object, T> builder = OptionImpl.createBuilder(type, STORAGE)
            .setId(OptionIdentifier.create(SodiumExtras.MOD_ID, path, type))
            .setName(text(key + ".title"))
            .setTooltip(text(key + ".desc"));
        if (impact != null) builder.setImpact(impact);
        return builder;
    }

    private static OptionImpl<Object, Boolean> toggle(String path, String key, BoolValue value, OptionImpact impact) {
        return builder(Boolean.class, path, key, impact)
            .setControl(TickBoxControl::new)
            .setBinding((s, v) -> value.set(v), s -> value.get())
            .build();
    }

    private static <E extends Enum<E>> OptionImpl<Object, E> enumOption(String path, String key, Class<E> type, EnumValue<E> value,
            Function<E, Component> names, OptionImpact impact) {
        E[] constants = type.getEnumConstants();
        Component[] labels = new Component[constants.length];
        for (int i = 0; i < constants.length; i++) labels[i] = names.apply(constants[i]);
        return builder(type, path, key, impact)
            .setControl(option -> new CyclingControl<>(option, type, labels))
            .setBinding((s, v) -> value.set(v), s -> value.get())
            .build();
    }

    private static int snap(int value, int min, int max, int step) {
        int clamped = Math.max(min, Math.min(max, value));
        return min + Math.round((clamped - min) / (float) step) * step;
    }

    private static OptionImpl<Object, Integer> intOption(String path, String key, IntValue value, int min, int max, int step,
            IntFunction<Component> formatter, OptionImpact impact) {
        return builder(Integer.class, path, key, impact)
            .setControl(option -> new SliderControl(option, min, max, step, formatter::apply))
            .setBinding((s, v) -> value.set(v), s -> snap(value.get(), min, max, step))
            .build();
    }

    // A distance shown in blocks and stored squared, as the config file always had it.
    private static OptionImpl<Object, Integer> squared(String path, String key, IntValue value, int min, int max, int step) {
        return builder(Integer.class, path, key, OptionImpact.HIGH)
            .setControl(option -> new SliderControl(option, min, max, step, BLOCKS::apply))
            .setBinding((s, blocks) -> value.set(blocks * blocks), s -> snap((int) Math.round(Math.sqrt(value.get())), min, max, step))
            .build();
    }

    private static OptionImpl<Object, Integer> percent(String path, String key, DoubleValue value) {
        return builder(Integer.class, path, key, null)
            .setControl(option -> new SliderControl(option, 0, 100, 1, PERCENT::apply))
            .setBinding((s, percent) -> value.set(percent / 100d), s -> (int) Math.round(value.get() * 100))
            .build();
    }
}
*///?}
