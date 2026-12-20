package toni.sodiumextras.feature;

// The "Details" switches (animated textures, particles, sky, weather, beacon beams), as in Sodium Extra. 1.19.2 only:
// the mixins (AnimatedTextureMixin, ParticleEngineMixin, SkyMixin, BeaconRendererMixin) are written for its renderer.
//? if <1.20 {
/*import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import toni.sodiumextras.ExtrasConfig;

public final class Details {
    private Details() {
    }

    // Whether this animated texture moves on this tick (when not, it keeps its current frame).
    public static boolean animates(TextureAtlasSprite sprite) {
        if (!ExtrasConfig.animations.get()) return false;
        if (sprite == null || !TextureAtlas.LOCATION_BLOCKS.equals(sprite.atlas().location())) return true;
        return switch (kind(sprite.getName())) {
            case WATER -> ExtrasConfig.animateWater.get();
            case LAVA -> ExtrasConfig.animateLava.get();
            case FIRE -> ExtrasConfig.animateFire.get();
            case PORTAL -> ExtrasConfig.animatePortal.get();
            case OTHER -> ExtrasConfig.animateBlocks.get();
        };
    }

    enum Kind { WATER, LAVA, FIRE, PORTAL, OTHER }

    // By the texture's path, so modded fluids and fires named like the vanilla ones ("block/..._still") count too.
    static Kind kind(ResourceLocation name) {
        String path = name.getPath();
        int slash = path.lastIndexOf('/');
        String file = slash < 0 ? path : path.substring(slash + 1);
        if (file.startsWith("water_")) return Kind.WATER;
        if (file.startsWith("lava_")) return Kind.LAVA;
        if (file.startsWith("fire_") || file.startsWith("soul_fire_")) return Kind.FIRE;
        if (file.equals("nether_portal")) return Kind.PORTAL;
        return Kind.OTHER;
    }

    public static boolean particles() {
        return ExtrasConfig.particles.get();
    }
}
*///?}
