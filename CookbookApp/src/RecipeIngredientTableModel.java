import javax.swing.table.AbstractTableModel;
import java.util.List;

public class RecipeIngredientTableModel extends AbstractTableModel {
    private List<RecipeIngredient> list;
    private String[] columnNames = {"ID Позиции", "ID Рецепта", "ID Ингредиента", "Количество", "Единица измерения"};

    public RecipeIngredientTableModel(List<RecipeIngredient> list) { this.list = list; }
    public int getRowCount() { return list.size(); }
    public int getColumnCount() { return columnNames.length; }
    public String getColumnName(int col) { return columnNames[col]; }
    public Object getValueAt(int row, int col) {
        RecipeIngredient ri = list.get(row);
        if (col == 0) return ri.getIdPosition();
        if (col == 1) return ri.getIdRecipe();
        if (col == 2) return ri.getIdIngredient();
        if (col == 3) return ri.getQuantity();
        if (col == 4) return ri.getUnit();
        return null;
    }
}
