package toni.sodiumextras.mixin.client;

// "Particles" switches (feature/Details). 1.19.2 only.
//? if <1.20 {
/*import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.WaterDropParticle;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import toni.sodiumextras.ExtrasConfig;
import toni.sodiumextras.feature.Stats;

@Mixin(ParticleEngine.class)
public abstract class ParticleEngineMixin {
    // every particle, from the game and from mods, goes through here
    @Inject(method = "add(Lnet/minecraft/client/particle/Particle;)V", at = @At("HEAD"), cancellable = true)
    private void sodium_extras$particles(Particle particle, CallbackInfo ci) {
        // rain splashes on the ground: WaterDropParticle itself (other splashes, e.g. from swimming, are subclasses and stay)
        if (!ExtrasConfig.particles.get() || (!ExtrasConfig.rainSplashParticles.get() && particle.getClass() == WaterDropParticle.class)) {
            Stats.count("particle_hidden");
            ci.cancel();
        }
    }

    @Inject(method = "destroy", at = @At("HEAD"), cancellable = true)
    private void sodium_extras$blockBreak(BlockPos pos, BlockState state, CallbackInfo ci) {
        if (!ExtrasConfig.blockBreakParticles.get()) {
            Stats.count("block_break_hidden");
            ci.cancel();
        }
    }

    @Inject(method = "crack", at = @At("HEAD"), cancellable = true)
    private void sodium_extras$blockHit(BlockPos pos, Direction side, CallbackInfo ci) {
        if (!ExtrasConfig.blockHitParticles.get()) ci.cancel();
    }

    // Forge: blocks with their own hit effects are asked here instead of crack()
    @Inject(method = "addBlockHitEffects", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
    private void sodium_extras$blockHitForge(BlockPos pos, BlockHitResult target, CallbackInfo ci) {
        if (!ExtrasConfig.blockHitParticles.get()) ci.cancel();
    }
}
*///?}
