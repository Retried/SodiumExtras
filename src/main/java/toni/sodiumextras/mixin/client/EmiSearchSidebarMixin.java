package toni.sodiumextras.mixin.client;

// "Hide JEI and EMI Until Searching" for EMI 1.1 (1.19.2): the search sidebar's item list (EMI's "index") is empty while
// nothing is typed into EMI's search field; a space shows everything. Favorites, craftables and the other sidebar kinds
// are left alone. Skipped when EMI is not installed (@Pseudo) or its classes differ (feature/RecipeViewers).
//? if <1.20 {
/*import java.util.List;
import java.util.function.Supplier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import toni.sodiumextras.ExtrasConfig;
import toni.sodiumextras.feature.Stats;
import toni.sodiumextras.feature.RecipeViewers;

@Pseudo
@Mixin(targets = "dev.emi.emi.screen.EmiScreenManager$ScreenSpace", remap = false)
public abstract class EmiSearchSidebarMixin {
    @Shadow
    @Final
    public boolean search;
    @Shadow
    @Final
    private Supplier<?> typeSupplier;

    @Inject(method = "getStacks", at = @At("HEAD"), cancellable = true, require = 0)
    private void sodium_extras$hideUntilSearching(CallbackInfoReturnable<List<?>> cir) {
        if (this.search && ExtrasConfig.hideRecipeListUntilSearching.get()
                && this.typeSupplier.get() instanceof Enum<?> type && type.name().equals("INDEX") && RecipeViewers.emiSearchEmpty()) {
            Stats.count("emi_hidden");
            cir.setReturnValue(List.of());
        }
    }
}
*///?}
