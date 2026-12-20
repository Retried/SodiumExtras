package mezz.jei.gui.filter;

/** JEI 11 (1.19.2): the search text of the ingredient list. Only the method mixin/client/JeiIngredientListMixin calls. */
public interface IFilterTextSource {
    String getFilterText();
}
