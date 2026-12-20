package toni.sodiumextras.mixin.client;

// "Animated Textures" switches (feature/Details): a texture that is switched off keeps its current frame. 1.19.2 only
// (1.20 moved animations to SpriteContents).
//? if <1.20 {
/*import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import toni.sodiumextras.feature.Details;
import toni.sodiumextras.feature.Stats;

// AnimatedTexture is package-private, so by name. It is an inner class: this$0 is the sprite it animates.
@Mixin(targets = "net.minecraft.client.renderer.texture.TextureAtlasSprite$AnimatedTexture")
public abstract class AnimatedTextureMixin {
    @Shadow(remap = false)
    @Final
    TextureAtlasSprite this$0;

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void sodium_extras$animations(CallbackInfo ci) {
        if (!Details.animates(this.this$0)) {
            Stats.count("animation_frozen");
            ci.cancel();
        }
    }
}
*///?}
