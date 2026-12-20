package toni.sodiumextras.mixin.client;

// "Hide JEI and EMI Until Searching" for JEI 11 (1.19.2): JEI can already hide its list while the search is empty, this
// switches that on. An empty search hides the list, a space shows everything. Skipped when JEI is not installed (@Pseudo)
// or the method is not there (other JEI versions).
//? if <1.20 {
/*import mezz.jei.gui.filter.IFilterTextSource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import toni.sodiumextras.ExtrasConfig;
import toni.sodiumextras.feature.Stats;

@Pseudo
@Mixin(targets = "mezz.jei.gui.overlay.IngredientListOverlayController", remap = false)
public abstract class JeiIngredientListMixin {
    @Shadow
    @Final
    private IFilterTextSource filterTextSource;

    @Inject(method = "isListHiddenWhenNotSearching", at = @At("HEAD"), cancellable = true, require = 0)
    private void sodium_extras$hideUntilSearching(CallbackInfoReturnable<Boolean> cir) {
        if (ExtrasConfig.hideRecipeListUntilSearching.get()) {
            String text = this.filterTextSource.getFilterText();
            boolean hidden = text == null || text.isEmpty();
            if (hidden) Stats.count("jei_hidden");
            cir.setReturnValue(hidden);
        }
    }
}
*///?}
