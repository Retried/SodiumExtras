package toni.sodiumextras.mixin.client;

import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import toni.sodiumextras.ExtrasConfig;
import toni.sodiumextras.feature.Stats;

/** Fast language reload: picking a language loads the language again, not every resource pack. */
//? if >=1.21 {
@Mixin(net.minecraft.client.gui.screens.options.LanguageSelectScreen.class)
//?} else {
/*@Mixin(net.minecraft.client.gui.screens.LanguageSelectScreen.class)
*///?}
public abstract class LanguageScreenMixin {
    //? if >=1.20 {
    @Redirect(method = "onDone", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;reloadResourcePacks()Ljava/util/concurrent/CompletableFuture;"))
    //?} else {
    /*// 1.19.2: the Done button's handler, a lambda in init(); m_96098_ is its SRG name (the refmap has no lambdas)
    @Redirect(method = {"lambda$init$0", "m_96098_"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;reloadResourcePacks()Ljava/util/concurrent/CompletableFuture;"))
    *///?}
    private CompletableFuture<Void> sodium_extras$fastLanguageReload(Minecraft minecraft) {
        if (!ExtrasConfig.fastLanguageReload.get()) return minecraft.reloadResourcePacks();
        minecraft.getLanguageManager().onResourceManagerReload(minecraft.getResourceManager());
        Stats.count("fast_language");
        return CompletableFuture.completedFuture(null);
    }
}
