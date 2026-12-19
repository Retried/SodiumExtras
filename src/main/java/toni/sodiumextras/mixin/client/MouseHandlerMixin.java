package toni.sodiumextras.mixin.client;

// Forge only, as the zoom (feature/Zoom): lowers the mouse sensitivity while zoomed in, so the view does not jump.
//? if forge {
/*import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import toni.sodiumextras.feature.Zoom;

@Mixin(MouseHandler.class)
public abstract class MouseHandlerMixin {
    @Shadow
    private double accumulatedDX;
    @Shadow
    private double accumulatedDY;

    @Inject(method = "turnPlayer", at = @At("HEAD"))
    private void sodium_extras$zoomSensitivity(CallbackInfo ci) {
        double scale = Zoom.sensitivity();
        if (scale != 1) {
            this.accumulatedDX *= scale;
            this.accumulatedDY *= scale;
        }
    }
}
*///?}
