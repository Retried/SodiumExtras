package toni.sodiumextras.mixin.client;

// "Beacon Beams" switch (feature/Details). 1.19.2 only.
//? if <1.20 {
/*import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BeaconRenderer;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import toni.sodiumextras.ExtrasConfig;
import toni.sodiumextras.feature.Stats;

@Mixin(BeaconRenderer.class)
public abstract class BeaconRendererMixin {
    @Inject(method = "render(Lnet/minecraft/world/level/block/entity/BeaconBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V",
        at = @At("HEAD"), cancellable = true)
    private void sodium_extras$beaconBeam(BeaconBlockEntity beacon, float partialTick, PoseStack poseStack, MultiBufferSource buffers,
            int light, int overlay, CallbackInfo ci) {
        if (!ExtrasConfig.beaconBeams.get()) {
            Stats.count("beacon_hidden");
            ci.cancel();
        }
    }
}
*///?}
