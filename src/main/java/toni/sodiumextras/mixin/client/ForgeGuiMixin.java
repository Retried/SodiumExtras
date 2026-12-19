package toni.sodiumextras.mixin.client;

//? if forge {
/*import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import toni.sodiumextras.feature.FpsHud;

// Forge 1.19.2 and 1.20.1 replace the HUD with ForgeGui, whose render never calls Gui.render (GuiMixin does nothing there).
// Named for dev runs (render) and for the game (SRG name): the refmap does not cover a Forge class.
@Pseudo
@Mixin(targets = "net.minecraftforge.client.gui.overlay.ForgeGui", remap = false)
public abstract class ForgeGuiMixin {
    // m_280421_: Gui.render(GuiGraphics, float) on 1.20.1; m_93030_: Gui.render(PoseStack, float) on 1.19.2
    @Inject(method = {"render", "m_280421_", "m_93030_"}, at = @At("TAIL"), remap = false, require = 1)
    private void sodium_extras$fpsCounter(GuiGraphicsExtractor graphics, float partialTick, CallbackInfo ci) {
        FpsHud.render(Minecraft.getInstance(), graphics);
    }
}
*///?}
