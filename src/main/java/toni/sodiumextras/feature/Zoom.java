package toni.sodiumextras.feature;

// Rubidium Extra's zoom, on Forge (1.19.2, 1.20.1): a key that magnifies the view, the mouse wheel to change the
// level, a smooth or linear transition, lower mouse sensitivity (MouseHandlerMixin) and an optional cinematic camera.
// The other loaders have zoom mods of their own (Zoomify, Ok Zoomer), so this is Forge only.
//? if forge {
/*import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import org.lwjgl.glfw.GLFW;
import toni.sodiumextras.ExtrasConfig;
import toni.sodiumextras.ExtrasConfig.ZoomCinematic;
import toni.sodiumextras.ExtrasConfig.ZoomKeyMode;

public final class Zoom {
    public static final KeyMapping KEY = new KeyMapping("key.sodium_extras.zoom", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_C,
        "key.categories.sodium_extras");
    private static final double MAX_LEVEL = 50;
    // one wheel step multiplies or divides the level by this
    private static final double SCROLL_STEP = 1.25;
    // LINEAR: how much of the field of view changes per tick; SMOOTH: which part of the way is covered per tick
    private static final double LINEAR_SPEED = 0.1;
    private static final double SMOOTH_SPEED = 0.5;

    private static boolean zoomed;
    private static boolean toggled;
    // the magnification asked for (the key starts it at the configured level, the wheel changes it)
    private static double level = Double.NaN;
    // the field of view multiplier: last tick's and this tick's, interpolated per frame
    private static double previousFov = 1;
    private static double fov = 1;
    // the cinematic camera setting from before the zoom, while ours is on
    private static Boolean savedSmoothCamera;

    private Zoom() {
    }

    public static void register(IEventBus modBus) {
        modBus.addListener((RegisterKeyMappingsEvent event) -> event.register(KEY));
        MinecraftForge.EVENT_BUS.addListener(Zoom::tick);
        MinecraftForge.EVENT_BUS.addListener(Zoom::computeFov);
        MinecraftForge.EVENT_BUS.addListener(Zoom::scroll);
    }

    // The zoom's share of the mouse sensitivity (MouseHandlerMixin): 1 when it does not lower it.
    public static double sensitivity() {
        boolean lower = ExtrasConfig.zoomLowerSensitivity.get() || ExtrasConfig.zoomCinematicCamera.get() == ZoomCinematic.MULTIPLIED;
        return lower ? fov : 1;
    }

    private static double startLevel() {
        return Math.max(2, Math.min(MAX_LEVEL, ExtrasConfig.zoomLevel.get()));
    }

    private static void tick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getInstance();
        if (Double.isNaN(level)) level = startLevel();

        ZoomKeyMode mode = ExtrasConfig.zoomKeyMode.get();
        boolean pressed = false;
        while (KEY.consumeClick()) pressed = true;
        boolean wasZoomed = zoomed;
        switch (mode) {
            case HOLD -> zoomed = KEY.isDown();
            case TOGGLE -> {
                if (pressed) toggled = !toggled;
                zoomed = toggled;
            }
            case PERSISTENT -> {
                zoomed = true;
                if (pressed) level = startLevel();
            }
        }
        if (mode != ZoomKeyMode.TOGGLE) toggled = false;
        if (mc.player == null) zoomed = false;
        // every zoom starts at the configured level
        if (!zoomed && wasZoomed) level = startLevel();

        cinematic(mc);

        double target = zoomed ? 1 / level : 1;
        previousFov = fov;
        fov = switch (ExtrasConfig.zoomTransition.get()) {
            case OFF -> target;
            case LINEAR -> fov < target ? Math.min(target, fov + LINEAR_SPEED) : Math.max(target, fov - LINEAR_SPEED);
            case SMOOTH -> Math.abs(target - fov) < 0.001 ? target : fov + (target - fov) * SMOOTH_SPEED;
        };
    }

    private static void cinematic(Minecraft mc) {
        boolean wanted = zoomed && ExtrasConfig.zoomCinematicCamera.get() != ZoomCinematic.OFF;
        if (wanted && savedSmoothCamera == null) {
            savedSmoothCamera = mc.options.smoothCamera;
            mc.options.smoothCamera = true;
        } else if (!wanted && savedSmoothCamera != null) {
            mc.options.smoothCamera = savedSmoothCamera;
            savedSmoothCamera = null;
        }
    }

    private static void computeFov(ViewportEvent.ComputeFov event) {
        // only the world's field of view, not the hand's
        if (!event.usedConfiguredFov() || (fov == 1 && previousFov == 1)) return;
        double partial = event.getPartialTick();
        event.setFOV(event.getFOV() * (previousFov + (fov - previousFov) * partial));
    }

    private static void scroll(InputEvent.MouseScrollingEvent event) {
        if (!zoomed || !ExtrasConfig.zoomScrolling.get() || Minecraft.getInstance().screen != null) return;
        double delta = event.getScrollDelta();
        if (delta == 0) return;
        level = Math.max(1, Math.min(MAX_LEVEL, delta > 0 ? level * SCROLL_STEP : level / SCROLL_STEP));
        // the wheel zooms instead of changing the hotbar slot
        event.setCanceled(true);
    }
}
*///?}
