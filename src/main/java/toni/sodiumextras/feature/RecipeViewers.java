package toni.sodiumextras.feature;

// "Hide JEI and EMI Until Searching": what the EMI mixin (mixin/client/EmiSearchSidebarMixin) needs from EMI, reached by
// name, since EMI is an optional mod with no API for its search field. 1.19.2 only.
//? if <1.20 {
/*import java.lang.reflect.Field;
import net.minecraft.client.gui.components.EditBox;
import toni.sodiumextras.SodiumExtras;

public final class RecipeViewers {
    private static Field emiSearch;
    private static boolean emiBroken;

    private RecipeViewers() {
    }

    // EMI's search field (EmiScreenManager.search, an EditBox) is empty; false when it can't be read.
    public static boolean emiSearchEmpty() {
        if (emiBroken) return false;
        try {
            if (emiSearch == null) emiSearch = Class.forName("dev.emi.emi.screen.EmiScreenManager").getField("search");
            Object widget = emiSearch.get(null);
            return widget instanceof EditBox box && box.getValue().isEmpty();
        } catch (ReflectiveOperationException | LinkageError | RuntimeException e) {
            emiBroken = true;
            SodiumExtras.LOG.warn("Could not read EMI's search field: the EMI item list is not hidden", e);
            return false;
        }
    }
}
*///?}
