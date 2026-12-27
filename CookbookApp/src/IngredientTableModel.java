import javax.swing.table.AbstractTableModel;
import java.util.List;

public class IngredientTableModel extends AbstractTableModel {
    private List<Ingredient> list;
    private String[] columnNames = {"ID Ингредиента", "Название продукта", "Калорийность (ккал)"};

    public IngredientTableModel(List<Ingredient> list) { this.list = list; }
    public int getRowCount() { return list.size(); }
    public int getColumnCount() { return columnNames.length; }
    public String getColumnName(int col) { return columnNames[col]; }
    public Object getValueAt(int row, int col) {
        Ingredient i = list.get(row);
        if (col == 0) return i.getIdIngredient();
        if (col == 1) return i.getIngredientName();
        if (col == 2) return i.getCalories();
        return null;
    }
}
