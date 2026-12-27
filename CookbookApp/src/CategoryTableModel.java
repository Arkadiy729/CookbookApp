import javax.swing.table.AbstractTableModel;
import java.util.List;

public class CategoryTableModel extends AbstractTableModel {
    private List<Category> list;
    private String[] columnNames = {"ID Категории", "Название категории"};

    public CategoryTableModel(List<Category> list) { this.list = list; }
    public int getRowCount() { return list.size(); }
    public int getColumnCount() { return columnNames.length; }
    public String getColumnName(int col) { return columnNames[col]; }
    public Object getValueAt(int row, int col) {
        Category c = list.get(row);
        if (col == 0) return c.getIdCategory();
        if (col == 1) return c.getCategoryName();
        return null;
    }
}
