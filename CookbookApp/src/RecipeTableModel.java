import javax.swing.table.AbstractTableModel;
import java.util.List;

public class RecipeTableModel extends AbstractTableModel {
    private List<Recipe> list;
    private String[] columnNames = {"ID Рецепта", "Категория", "Автор", "Название блюда", "Время (мин)", "Описание приготовления"};

    public RecipeTableModel(List<Recipe> list) { this.list = list; }
    public int getRowCount() { return list.size(); }
    public int getColumnCount() { return columnNames.length; }
    public String getColumnName(int col) { return columnNames[col]; }
    public Object getValueAt(int row, int col) {
        Recipe r = list.get(row);
        if (col == 0) return r.getIdRecipe();
        if (col == 1) return r.getCategoryInfo();
        if (col == 2) return r.getAuthorInfo();
        if (col == 3) return r.getDishName();
        if (col == 4) return r.getCookingTime();
        if (col == 5) return r.getCookingDescription();
        return null;
    }
}
