package toni.sodiumextras.mixin.client;

// "Sky" and "Weather" switches (feature/Details): the sky, stars, sun, moon, falling rain and snow.
// 1.19.2 only. A dimension with its own sky or weather renderer (Forge DimensionSpecialEffects) is only affected by the
// "Sky" and "Weather" switches, which skip the whole method.
//? if <1.20 {
/*import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Matrix4f;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import toni.sodiumextras.ExtrasConfig;
import toni.sodiumextras.feature.Stats;

@Mixin(LevelRenderer.class)
public abstract class SkyMixin {
    @Inject(method = "renderSky", at = @At("HEAD"), cancellable = true)
    private void sodium_extras$sky(PoseStack poseStack, Matrix4f projection, float partialTick, Camera camera, boolean foggy,
            Runnable setupFog, CallbackInfo ci) {
        if (!ExtrasConfig.sky.get()) {
            // the fog is still set up as the vanilla code does before drawing anything
            setupFog.run();
            Stats.count("sky_hidden");
            ci.cancel();
        }
    }

    // Sun, moon and stars are drawn with additive blending, so an alpha of 0 hides them. Only @ModifyArg and @Inject
    // here (no @Redirect), so other mods that change the sky keep working.
    @Unique
    private float sodium_extras$sunMoonAlpha = 1f;

    // setShaderColor in renderSky: 0 the sky color, 1 the sunrise glow, 2 sun and moon (alpha = no rain), 3 the stars
    @ModifyArg(method = "renderSky", index = 3, at = @At(value = "INVOKE", ordinal = 2,
        target = "Lcom/mojang/blaze3d/systems/RenderSystem;setShaderColor(FFFF)V"))
    private float sodium_extras$sun(float alpha) {
        this.sodium_extras$sunMoonAlpha = alpha;
        if (ExtrasConfig.sun.get()) return alpha;
        Stats.count("sun_hidden");
        return 0f;
    }

    // setShaderTexture in renderSky: 0 the sun, 1 the moon
    @Inject(method = "renderSky", at = @At(value = "INVOKE", ordinal = 1, shift = At.Shift.AFTER,
        target = "Lcom/mojang/blaze3d/systems/RenderSystem;setShaderTexture(ILnet/minecraft/resources/ResourceLocation;)V"))
    private void sodium_extras$moon(CallbackInfo ci) {
        if (ExtrasConfig.sun.get() != ExtrasConfig.moon.get()) {
            RenderSystem.setShaderColor(1f, 1f, 1f, ExtrasConfig.moon.get() ? this.sodium_extras$sunMoonAlpha : 0f);
            if (!ExtrasConfig.moon.get()) Stats.count("moon_hidden");
        }
    }

    @ModifyArg(method = "renderSky", index = 3, at = @At(value = "INVOKE", ordinal = 3,
        target = "Lcom/mojang/blaze3d/systems/RenderSystem;setShaderColor(FFFF)V"))
    private float sodium_extras$stars(float alpha) {
        if (ExtrasConfig.stars.get()) return alpha;
        Stats.count("stars_hidden");
        return 0f;
    }

    @Inject(method = "renderSnowAndRain", at = @At("HEAD"), cancellable = true)
    private void sodium_extras$weather(LightTexture lightTexture, float partialTick, double x, double y, double z, CallbackInfo ci) {
        if (!ExtrasConfig.weather.get()) {
            Stats.count("weather_hidden");
            ci.cancel();
        }
    }

}
*///?}
