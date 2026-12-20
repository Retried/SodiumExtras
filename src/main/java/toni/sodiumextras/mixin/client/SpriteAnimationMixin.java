package toni.sodiumextras.mixin.client;

// "Animated Textures" switches (feature/Details): a texture that is switched off keeps its current frame. 1.19.2 only
// (1.20 moved animations to SpriteContents).
// The atlas asks each sprite for its ticker once per reload and ticks it every frame; this hands it a ticker that only
// passes the tick on while the texture may move. No mixin into the package-private AnimatedTexture: its outer-instance
// field has an SRG name in the real game, and a failed mixin there turns every animated texture into the missing texture.
//? if <1.20 {
/*import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.Tickable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import toni.sodiumextras.feature.Details;
import toni.sodiumextras.feature.Stats;

@Mixin(TextureAtlasSprite.class)
public abstract class SpriteAnimationMixin {
    @Unique
    private Tickable sodium_extras$ticker;

    @Inject(method = "getAnimationTicker", at = @At("RETURN"), cancellable = true)
    private void sodium_extras$switchableTicker(CallbackInfoReturnable<Tickable> cir) {
        Tickable original = cir.getReturnValue();
        if (original == null) return;
        if (this.sodium_extras$ticker == null) {
            TextureAtlasSprite sprite = (TextureAtlasSprite) (Object) this;
            this.sodium_extras$ticker = () -> {
                if (Details.animates(sprite)) original.tick();
                else Stats.count("animation_frozen");
            };
        }
        cir.setReturnValue(this.sodium_extras$ticker);
    }
}
*///?}
