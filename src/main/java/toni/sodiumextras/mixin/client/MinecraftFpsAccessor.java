package toni.sodiumextras.mixin.client;

// 1.19.2 has no Minecraft.getFps(): read the private static field instead.
//? if <1.20 {
/*import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Minecraft.class)
public interface MinecraftFpsAccessor {
    @Accessor("fps")
    static int sodium_extras$getFps() {
        throw new AssertionError();
    }
}
*///?}
